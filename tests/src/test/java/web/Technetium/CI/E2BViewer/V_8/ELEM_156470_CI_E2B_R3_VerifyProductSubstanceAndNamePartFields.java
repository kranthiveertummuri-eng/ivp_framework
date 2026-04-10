package web.Technetium.CI.E2BViewer.V_8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.technetium.V_8_1.ELEM_156470_VerifyProductSubstanceAndNamePartFieldsImpl;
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

import static data.enums.caseintake.StorageFileName.E2B_ELEM_156470_PRODUCT;
import static utils.E2bFormUtil.getUniqueE2bR3EmaForm;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_156470_CI_E2B_R3_VerifyProductSubstanceAndNamePartFields extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-156470")})
    @Description("E2B R3 - Verify the Product Substance and Name Part Fields should displayed on UI and Viewer")
    @Test(groups = {"ELEM-156470", "Formal", "V8", "Sanity"})
    public void ELEM_156470_CI_E2B_R3_VerifyProductSubstanceAndNamePartFields() {

        File file = getUniqueE2bR3NewForm(E2B_ELEM_156470_PRODUCT);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(inboxItemModel), expectedE2BData())).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new ELEM_156470_VerifyProductSubstanceAndNamePartFieldsImpl("IVP-001",
                "IVP-001 invented name",
                "IVP-001 scientific name",
                "IVP-001 trademark name",
                "IVP-001 strength name",
                "IVP-001 form name",
                "IVP-001 container name",
                "IVP-001 device name",
                "IVP-001 intended name",
                "Starch",
                "4",
                "2.0")).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-156470", pdfFile.getName());
        }
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("G.k.2.2.EU.1", "IVP-001 invented name");
        expectedData.put("G.k.2.2.EU.2", "IVP-001 scientific name");
        expectedData.put("G.k.2.2.EU.3", "IVP-001 trademark name");
        expectedData.put("G.k.2.2.EU.4", "IVP-001 strength name");
        expectedData.put("G.k.2.2.EU.5", "IVP-001 form name");
        expectedData.put("G.k.2.2.EU.6", "IVP-001 container name");
        expectedData.put("G.k.2.2.EU.7", "IVP-001 device name");
        expectedData.put("G.k.2.2.EU.8", "IVP-001 intended name");
        expectedData.put("G.k.2.3.r.2a", "2.0");
        expectedData.put("G.k.2.3.r.2b", "4");
        return expectedData;
    }
}
