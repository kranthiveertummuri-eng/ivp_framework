package web.caseintake.inboxitems.ELEM_81012;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.PORTUGESE_BRAZIL;
import static java.time.Duration.ofMinutes;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyTheSystemIsAbleToExtractDataFromSourceDocumentPortugeseTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks(@TmsLink("ELEM-83695"))
    @Description("To verify the system is able to extract data from source document(4 Samples one by one for both Translation and OCR Engine)")
    @Test(groups = {"Smoke"})
    public void toVerifyTheSystemIsAbleToExtractDataFromSourceDocumentPortugeseTest() {
        sdDto = getSdModelByFileName(PORTUGESE_BRAZIL);
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(PORTUGESE_BRAZIL, "application/pdf");
        String expectedText = "A 50-year-old male patient was hospitalized after taking Wonder Drug US High fever, nausea, headache, and rash were serious events reported as of November 1, 2021. Patient's birth date is 01-JUL- 1971. Your healthcare professional, a physician, has reported the problem.";
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(globalInbox, sdDto))
                .add(new SendDocumentForProcessingAndTranslatingFeature(globalInbox, getSdModel()))
                .add(new ClassifyDocumentInEphesoftFrameFeature(globalInbox, "Unidentified Form"))
                .add(new WaitForDesiredTimeToGetInboxProcessedFeature(globalInbox, getOriginalFileDocumentStatus(), ofMinutes(15)))
                .add(new AcceptSourceGroupFeature(globalInbox, SourceGroup.GROUP1))
                .trigger();

        //String narrativeText = SOQLHelpers.getCaseNarrativeTextFromIntakeByInboxId(globalInbox.getId());
       // Assert.assertEquals(narrativeText, expectedText, "Narrative Text is mismatching");
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .translateLanguage("Portuguese (Brazil)")
                .build()
                .editOf(sdDto);
    }

    private SDDto getOriginalFileDocumentStatus() {
        return SDDto.builder()
                .fileName(PORTUGESE_BRAZIL.getName())
                .documentStatus(DocumentExtractionStatusCIIB.COMPLETE.getName())
                .build();
    }

}
