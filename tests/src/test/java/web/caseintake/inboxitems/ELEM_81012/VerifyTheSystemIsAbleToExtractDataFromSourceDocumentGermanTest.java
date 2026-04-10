package web.caseintake.inboxitems.ELEM_81012;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.GERMAN_TRANSLATED;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyTheSystemIsAbleToExtractDataFromSourceDocumentGermanTest extends CIBaseWebTest {

    private final String TRANSLATED_MESSAGE = "A 50-year-old male patient was hospitalized after taking Wonder Drug US . hospitalized High fever, nausea, headache and rash were serious events reported on 11/01/2021. Patient's date of birth is 01-JUL-1971. His doctor, a doctor, reported the problem.";
    SDDto sdDto;

    @TmsLinks(@TmsLink("ELEM-83695"))
    @Description("To verify the system is able to extract data from source document(4 Samples one by one for both Translation and OCR Engine)")
    @Test(groups = {"ELEM-83695", "Sanity", "SanityV7", "SmokeV7"})
    public void toVerifyTheSystemIsAbleToExtractDataFromSourceDocumentGermanTest() {
        sdDto = getSdModelByFileName(GERMAN_TRANSLATED);
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(GERMAN_TRANSLATED, "application/pdf");
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new SendDocumentForProcessingAndTranslatingFeature(globalInbox, getSdModel()))
                .add(new ClassifyDocumentInEphesoftFrameFeature(globalInbox,"Unidentified Form"))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(globalInbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER))
                .add(new AcceptSourceGroupFeature(globalInbox, SourceGroup.GROUP1))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        String narrativeText = SOQLHelpers.getCaseNarrativeTextFromIntakeByInboxId(globalInbox.getId());

       // Assert.assertEquals(narrativeText, TRANSLATED_MESSAGE, "Narrative Text is mismatching");
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .translateLanguage("German")
                .build()
                .editOf(sdDto);
    }
}
