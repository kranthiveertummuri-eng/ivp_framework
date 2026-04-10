package web.Technetium.CI.ACK.V_8_1;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeAsInvalidOtherFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;


public class ELEM_166963_CI_E2B_R3EMA_VerifyIntakeNumberInPositiveACKForR3EMASingleICSR extends NoLoginWebTest {

    InboxComponentModel inboxItemModel, intake;

    @TmsLinks({@TmsLink("ELEM-166963")})
    @Description("E2B R3 EMA | Single ICSR | Generate Positive ACK when Intake Invalid and Include \"Intake Number\" in Positive ACK")
    @Test(groups = {"ELEM-166963", "Formal", "V8", "Sanity"})
    public void verifyIntakeNumberInPositiveACKForR3EMAMultiICSR_ELEM_166963() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_166963);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new MarkIntakeAsInvalidOtherFeature(intake)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(), UserType.EU_STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166963", pdfFile.getName());
        }
    }

    private List<Map<String, String>> expectedAckData() {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> AckData = new HashMap<>();
        AckData.put("ACK.A.4", "All ICSR loaded into system");
        AckData.put("ACK.B.r.2", intake.getIntakeItem());
        AckData.put("ACK.B.r.6", "ICSR message successfully loaded");
        expectedData.add(AckData);
        return expectedData;
    }

}
