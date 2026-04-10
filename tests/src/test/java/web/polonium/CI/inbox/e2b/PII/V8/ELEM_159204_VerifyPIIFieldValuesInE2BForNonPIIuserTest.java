package web.polonium.CI.inbox.e2b.PII.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.E2B_PVI_FULL;
import static utils.E2bFormUtil.getUniqueE2bPviForm;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_159204_VerifyPIIFieldValuesInE2BForNonPIIuserTest extends NoLoginWebTest {
    private SDDto getSDModel;

    @TmsLinks({@TmsLink("ELEM-159204")})
    @Description("E2B Flow | PII User | Intake/Case | Verify source documents marked as invalid should not be taken downstream when creating intake/case record")
    @Test(groups = {"ELEM-159204", "FormalV8", "RegressionV8", "V8", "English"})
    public void ELEM_159204_VerifyPIIFieldValuesInE2BForNonPIIuserTest() {
        File fileR2 = getUniqueE2bPviForm(E2B_PVI_FULL);
        InboxComponentModel inboxR2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(fileR2);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxR2, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        String fileNameR2=APIPageFactory.getInboxQuery().getRedactedFileNameByInboxItem(inboxR2.getInboxItem(),
                "Redacted_"+ StringUtils.substringBeforeLast(inboxR2.getFileName(), ".") + "_001" + "%.pdf", AppUser.CASE_INTAKE_US_SUPERVISOR);
        getSDModel=  SDDto.builder()
                .fileName(fileNameR2)
                .build();
        add(new VerifyE2BBoxPreviewerDataFeature(inboxR2, getSDModel, expectedE2BDataR2())).trigger();
        File fileR3 = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        InboxComponentModel inboxR3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(fileR3);
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_EU_USER2)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxR3, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        String fileNameR3=APIPageFactory.getInboxQuery().getRedactedFileNameByInboxItem(inboxR3.getInboxItem(),
                "Redacted_"+ StringUtils.substringBeforeLast(inboxR3.getFileName(), ".") + "_001" + "%.pdf", AppUser.CASE_INTAKE_EU_USER1);
        getSDModel=  SDDto.builder()
                .fileName(fileNameR3)
                .build();
        add(new VerifyE2BBoxPreviewerDataFeature(inboxR3, getSDModel, expectedE2BDataR3())).trigger();
    }
    private Map<String, String> expectedE2BDataR2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("Reporter title", "PROTECTED");
        expectedData.put("Reporter given name", "PROTECTED");
        expectedData.put("Reporter Middle Name", "PROTECTED");
        expectedData.put("Reporter family name", "PROTECTED");
        expectedData.put("Reporter organization", "PROTECTED");
        expectedData.put("Reporter Department", "PROTECTED");
        expectedData.put("Reporter street", "PROTECTED");
        expectedData.put("Reporter City", "PROTECTED");
        expectedData.put("Reporter State or Province", "PROTECTED");
        expectedData.put("Reporter postcode", "PROTECTED");
        expectedData.put("Patient", "PROTECTED");
        expectedData.put("GP medical record number", "PROTECTED");
        expectedData.put("Specialist Record Number", "PROTECTED");
        expectedData.put("Hospital Record Number", "PROTECTED");
        expectedData.put("Investigation Number", "PROTECTED");
        expectedData.put("Date of birth", "PROTECTED");
        expectedData.put("Age value", "PROTECTED");
        expectedData.put("Age unit", "PROTECTED");
        expectedData.put("Patient Age Group", "PROTECTED");
        expectedData.put("Sex", "PROTECTED");

        return expectedData;
    }private Map<String, String> expectedE2BDataR3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("Reporter’s Given Name", "PROTECTED");
        expectedData.put("Reporter’s Family Name", "PROTECTED");
        expectedData.put("Patient (name or initials)", "PROTECTED");
        expectedData.put("Patient Medical Record Number(s) and Source(s) of the", "PROTECTED");
        expectedData.put("Record Number (Investigation Number)", "PROTECTED");
        expectedData.put("Date of Birth", "PROTECTED");
        expectedData.put("Age at Time of Onset of Reaction / Event (number)", "PROTECTED");
        expectedData.put("Age at Time of Onset of Reaction / Event (unit)", "PROTECTED");
        expectedData.put("Sex", "PROTECTED");
        return expectedData;
    }
}
