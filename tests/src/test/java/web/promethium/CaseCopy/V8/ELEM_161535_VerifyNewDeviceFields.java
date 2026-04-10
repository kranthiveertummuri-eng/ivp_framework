package web.promethium.CaseCopy.V8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseprocessing.CreateCaseCopyImpl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.ManualEncodeAndSaveFirstProductFromSearchResultsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_161535_VerifyNewDeviceFields extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private ProductComponentModel productModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161535_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        productModel = ProductComponentModel.builder()
                .drugIndicator(ProductIndicatorSnowflake.DEVICE.getLabelLocalized())
                .productNameAsReported(ProductEncodingTerms.ALCOHOL_PAD)
               // .procode("AP001")
                .deviceReportType(DeviceReportType.ADVERSE_EVENT.getText())
                .classificationOfIncident(ClassificationOfIncident.SPECIAL_ACCESS_PROGRAM.getText())
                .wasTheDeviceLabeledSterile(true)
                .availabilityOfDeviceForEvaluation(AvailabilityForEvaluation.OTHER.getText())
                .nonEvalutationJustification("Non Evaluated Device")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161535")})
    @Description("V8 Case Copy | CP | Verify New Fields copied under Device details Section for case copy.")
    @Test(groups = {"ELEM-161535", "SanityV8", "V8", "Promethium"})
    public void VerifyNewDeviceFieldsWithCaseCopyTest_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModel)).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productModel))).trigger();
        add(new CreateCaseCopyImpl(caseModel.getCaseNumber())).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productModel))).trigger();
    }
}
