package web.actinium.v_7_2;

import data.dto.EventProductAssessmentsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import db.objects.RefProductSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.eventproductassessments.VerifyEventProductAssessmentInEPAGrid_Impl;
import domain.web.featuresimpl.caseintake.eventproductassessments.VerifyThatEventProductAssessmentHasListedness_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_153206_CI_Japan_Verify_EPA_creation_and_Listedness_generation extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String productApprovalName;
    private String productName;
    private String eventName = "嘔吐";

    private EventProductAssessmentsGridDto eventProductAssessmentsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153206_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        RefProductHierarchyModel product = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0645.getProduct();
        productApprovalName = product.getApprovalName();
        productName = product.getProductNameLocalized();

        eventProductAssessmentsGridDto = EventProductAssessmentsGridDto.builder()
                .event(eventName)
                .productName(productName)
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-153206")})
    @Test(description = "Japan | Verify EPA creation and Listedness generation",
            groups = {"ELEM-153206", "Smoke", "Formal", "Japan"})
    public void ELEM_153206_CI_Japan_Verify_EPA_creation_and_Listedness_generation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productApprovalName)).trigger();
        add(new EncodeEventAndSaveFeature(eventName)).trigger();
        add(new VerifyEventProductAssessmentInEPAGrid_Impl(eventProductAssessmentsGridDto)).trigger();
        add(new VerifyThatEventProductAssessmentHasListedness_Impl(eventName)).trigger();
    }

}
