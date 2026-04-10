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
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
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

public class ELEM_167617_CI_E2B_R3_VerifyDVRSeverityHasReducedToWarning extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-167617")})
    @Description("V8.1 | E2B R3 EMA | Verify that the DVR severity has been reduced to warning from error for element Number - C.5.4 [Study Type Where Reaction(s) / Event(s) Were Observed]")
    @Test(groups = {"ELEM-167617", "Formal", "V8", "Regression"})
    public void ELEM_167617_CI_E2B_R3_VerifyDVRSeverityHasReducedToWarning() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_167617);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel))).trigger();
        add(new OpenAndVerifyDVRReportWithSeverity(inboxItemModel, getSDModel(inboxItemModel), expectedDVRData(), dvrModel(), UserType.EU_STANDARD_USER, "Warnings")).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167617", pdfFile.getName());
        }
    }


    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }

    private Map<String, String> expectedDVRData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.5.4", "Study Type Where Reaction(s) / Event(s) Were Observed - C.5.4 must be provided when Type of report - C.1.3 is equal to 2 (Report from studies)");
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
