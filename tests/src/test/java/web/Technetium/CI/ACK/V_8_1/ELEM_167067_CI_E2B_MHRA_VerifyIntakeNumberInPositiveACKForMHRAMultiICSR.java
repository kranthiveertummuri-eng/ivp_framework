package web.Technetium.CI.ACK.V_8_1;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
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

import static utils.E2bFormUtil.getUniqueE2bBpMHRAForm;


public class ELEM_167067_CI_E2B_MHRA_VerifyIntakeNumberInPositiveACKForMHRAMultiICSR extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> intake;

    @TmsLinks({@TmsLink("ELEM-167067")})
    @Description("E2B R2 MHRA | Single ICSR | Generate Positive ACK when Intake Invalid and Include \"Intake Number\" in Positive ACK")
    @Test(groups = {"ELEM-167067", "Formal", "V8", "Sanity"})
    public void verifyIntakeNumberInPositiveACKForMHRASingleICSR_ELEM_167066() {
        File file = getUniqueE2bBpMHRAForm("ELEM-167067.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        intake = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake.get(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new MarkIntakeAsInvalidOtherFeature(intake.get(0))).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake.get(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intake.get(1))).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(), UserType.STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167067", pdfFile.getName());
        }
    }

    private List<Map<String, String>> expectedAckData() {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> AckData = new HashMap<>();
        AckData.put("A.1.6", "All ICSR loaded into system");
        AckData.put("B.1.3", intake.get(0).getIntakeItem());
        AckData.put("B.1.8", "ICSR message successfully loaded");
        expectedData.add(AckData);
        return expectedData;
    }

}
