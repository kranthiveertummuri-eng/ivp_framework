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

import static utils.E2bFormUtil.getUniqueE2bR2NewForm;


public class ELEM_167064_CI_E2B_R2FDA_VerifyIntakeNumberInPositiveACKForR2FDASingleICSR extends NoLoginWebTest {

    InboxComponentModel inboxItemModel, intake;


    @TmsLinks({@TmsLink("ELEM-167064")})
    @Description("E2B R2 FDA | Single ICSR | Generate Positive ACK when Intake Invalid and Include \"Intake Number\" in Positive ACK")
    @Test(groups = {"ELEM-167064", "Formal", "V8", "Sanity"})
    public void verifyIntakeNumberInPositiveACKForR2FDASingleICSR_ELEM_167064() {
        File file = getUniqueE2bR2NewForm(StorageFileName.E2B_ELEM_167064);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new MarkIntakeAsInvalidOtherFeature(intake)).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(), UserType.STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167064", pdfFile.getName());
        }
    }

    private List<Map<String, String>> expectedAckData() {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> AckData = new HashMap<>();
        AckData.put("A.1.6", "All ICSR loaded into system");
        AckData.put("B.1.3", intake.getIntakeItem());
        AckData.put("B.1.8", "ICSR message successfully loaded");
        expectedData.add(AckData);
        return expectedData;
    }

}
