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

public class ELEM_166790_CI_E2B_R3_VerifyAA_CADetailsInACKForR3MultipleICSR extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-166790")})
    @Description("R3 Ack Enhancement | Verify AA and CA details should appear in Positive ACK received when Multi ISCR is loaded successfully")
    @Test(groups = {"ELEM-166790", "Formal", "V8", "Sanity"})
    public void verifyAA_CADetailsInACKForR3MultipleICSR_ELEM_166790() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_166790);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel())).trigger();
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(0))).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(1))).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(2))).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(), UserType.EU_STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166790", pdfFile.getName());
        }
    }

    private List<Map<String, String>> expectedAckData() {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> AckData = new HashMap<>();
        AckData.put("ACK.A.4", "All ICSR loaded into system");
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
