package web.Technetium.CI.DVR.V_8_1;

import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.OpenAndVerifyDVRReportWithSeverity;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_167667_CI_E2B_R3_VerifyDVRSeverityHasReducedToWarning extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-167667")})
    @Description("V8.1 | E2B R3 EMA | Verify that the DVR severity has been reduced to warning from error for element Number C.1.1 (Sender's (case) Safety Report Unique Identifier)-2")
    @Test(groups = {"ELEM-167667", "Formal", "V8", "Regression"})
    public void ELEM_167667_CI_E2B_R3_VerifyDVRSeverityHasReducedToWarning() {
        File file1 = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_167667_1);
        InboxComponentModel inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file1);

        File file2 = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_167667_3);
        InboxComponentModel inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel1, getSDModel(inboxItemModel1))).trigger();
        add(new OpenAndVerifyDVRReportWithSeverity(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData1(), dvrModel(), UserType.EU_STANDARD_USER, "Warnings")).trigger();

        add(new WaitUntilInboxProcessedFeature(inboxItemModel2, getSDModel(inboxItemModel2))).trigger();
        add(new OpenAndVerifyDVRReportWithSeverity(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData2(), dvrModel(), UserType.EU_STANDARD_USER, "Warnings")).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167667", pdfFile.getName());
        }
    }


    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }

    private Map<String, String> expectedDVRData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.1.1", "The element referred must have valid values in each checked section of the acceptable data pattern:[Extension =] The first 2 characters are not a valid country code.");
        return expectedData;
    }

    private Map<String, String> expectedDVRData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.1.1", "The element referred must have valid values in each checked section of the acceptable data pattern:[Extension =] The third character is not \"-\"");
        expectedData.put("C.1.1", "Sender's (case) Safety Report Unique Identifier - C.1.1 construction must be valid country code-senderid-sender report ref including dashes shown");
        return expectedData;
    }

    private DVRDto dvrModel(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }
}
