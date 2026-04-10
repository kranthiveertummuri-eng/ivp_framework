package web.caseintake.intakeitems.ELEM_68003;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static data.enums.caseintake.StorageFileName.R2_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class GenerateMultipleICSRTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-70845"), @TmsLink("ELEM-71047")})
    @Description("E2B Inbox item -> Multiple ICSR reports received -> 'Generate' button clicked " +
            "for E2B Viewer generation -> E2B Viewer generated successfully")
    @Test(groups = {"ELEM-70845", "ELEM-71047", "Smoke", "Sanity", "SanityV7"})
    public void generateMultipleICSRTest() {
        File file = getUniqueE2bR2Form(R2_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        Selenide.sleep(20000);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "There should be only 2 intake records.");
        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem());
        add(new LoginAnotherUserFeature(AppUser.CP_AUTOMATION_USER)).triggerWithoutLogin();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CP_AUTOMATION_USER.getName()))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CP_AUTOMATION_USER.getName()))
                .triggerWithoutLogin();
    }

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_002.pdf")
        );
    }
}
