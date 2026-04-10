package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.GERMAN_TRANSLATED;
import static data.picklists.DocumentExtractionStatusCIIB.COMPLETE;
import static helpers.SOQLHelpers.getCaseNarrativeTextFromIntakeByInboxId;
import static java.time.Duration.ofMinutes;
import static org.testng.Assert.assertTrue;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyGermanNLPTest extends CIBaseWebTest {

    SDDto sdDto;
    @TmsLink("22")
    @Description("Verify Translation/NLP")
    @Test
    public void verifyGermanNLPTest() {
        sdDto = getSdModelByFileName(GERMAN_TRANSLATED);
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(GERMAN_TRANSLATED, "application/pdf");
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(globalInbox, sdDto))
                .add(new SendDocumentForProcessingAndTranslatingFeature(globalInbox, getSdModel()))
                .add(new ClassifyDocumentInEphesoftFrameFeature(globalInbox,"Unidentified Form"))
                .add(new WaitForDesiredTimeToGetInboxProcessedFeature(globalInbox, getOriginalFileDocumentStatus(), ofMinutes(15)))
                .add(new AcceptSourceGroupFeature(globalInbox, SourceGroup.GROUP1))
                .trigger();

        String narrativeText = getCaseNarrativeTextFromIntakeByInboxId(globalInbox.getId());
        assertTrue(narrativeText.contains("fever, nausea, headache and rash were serious events reported"), "Narrative Text is mismatching");
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .translateLanguage("German")
                .build()
                .editOf(sdDto);
    }

    private SDDto getOriginalFileDocumentStatus() {
        return SDDto.builder()
                .fileName(GERMAN_TRANSLATED.getName())
                .documentStatus(COMPLETE.getName())
                .build();
    }

}
