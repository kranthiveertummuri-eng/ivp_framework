package web.Technetium.CI.ACK.V_8_1;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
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

public class ELEM_166791_CI_E2B_R3_VerifyAA_CADetailsInACKForR3MultipleICSR extends NoLoginWebTest {
    @TmsLinks({@TmsLink("ELEM-166791")})
    @Description("R3 Ack Enhancement | Multiple ICSR | Partial Acceptance | R3 Ack Enhancement | Verify AE ,CA and CR details should appear in generated Partial ACK when Multi ISCR is loaded and few failed due to some error")
    @Test(groups = {"ELEM-166791", "Formal", "V8", "Sanity"})
    public void verifyAA_CADetailsInACKForR3MultipleICSR_ELEM_166791() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_166791);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel())).trigger();
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(0))).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(1))).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(), UserType.EU_STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166791", pdfFile.getName());
        }
    }
    private List<Map<String, String>> expectedAckData() {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> AckData = new HashMap<>();
        AckData.put("ACK.A.4", "Partial acceptance, not all ICSR loaded into the system");
        AckData.put("ACK.B.r.6", "ICSR message contains fatal error");
        AckData.put("ACK.B.r.6", "ICSR message successfully loaded");
        expectedData.add(AckData);
        return expectedData;
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
