package web.Technetium.CI.ACK.V_8_1;


import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.*;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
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

import static utils.E2bFormUtil.*;

public class ELEM_166788_CI_E2B_R3_VerifyAA_CADetailsInACKForR3SingleICSR extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-166788")})
    @Description("R3 Ack Enhancement | Verify AA and CA details should appear in Positive ACK received when Single ISCR is loaded successfully")
    @Test(groups = {"ELEM-166788", "Formal", "V8", "Sanity"})
    public void verifyAA_CADetailsInACKForR3SingleICSR_ELEM_166788() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_166788);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel())).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intake)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(), UserType.EU_STANDARD_USER)).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166788", pdfFile.getName());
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
