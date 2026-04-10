package web.Technetium.CI.DVR.V_8_2;

import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductTypeSnowflake;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.OpenAndVerifyDVRReport;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class ELEM_174308_VerifyPVIB4k1InDVRE2BMappingTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    DVRDto dvrModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174308_CI() {
        dvrModel= DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174308")})
    @Description("E2B R2 PVI| Verify that B.4.k.1 field value set to Suspect and Warning DVR should generate When R2 PVI xml file contains blank value for B.4.k.1 field.")
    @Test(groups = {"ELEM-174308","FormalV8", "English"})
    public void ELEM_174308_VerifyPVIB4k1InDVRE2BMappingTest() {
        File file = getUniqueE2bPviForm(ELEM_173595);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new NavigateToInbox_Impl(inboxItemModel.getId()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel, getSDModel(), expectedDVRData(), dvrModel))
                .add(new CloseActiveSubtabInCIFeature())
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), expectedE2BData()))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyProductComponentFieldsFeature(inboxItemModel, ProductComponentModel.builder()
                        .productNameAsReported(ProductEncodingTerms.ISOSORBIDE_MONONITRATE)
                        .productType(ProductTypeSnowflake.COMPANY_SUSPECT)
                        .build()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-174308", pdfFile.getName());
        }
    }
    private SDDto getSDModel(){
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }

    private Map<String, String> expectedDVRData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.1", "Value of mandatory element tag[DRUGCHARACTERIZATION] is missing.System has defaulted it to 1 (Suspect).");
        return expectedData;
    }
    private Map<String, String> expectedE2BData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("Characterization of drug role", "Suspect");
        expectedData.put("B.4.k.1", "Suspect");
        return expectedData;
    }
}
