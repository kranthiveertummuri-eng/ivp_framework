package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM152856_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_152856_Validate_the_presence_of_fields_Dropout_Reason_and_Dose_Sequence extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String productNameAsReported = ProductEncodingTerms.CREAM;

    private ProductComponentModel drugProductComponentModelFullDateTime;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152856_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();


        drugProductComponentModelFullDateTime = ProductComponentModel.builder()
                .productNameAsReported(productNameAsReported)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-152856")})
    @Test(description = "V8 | CI | Validate the presence of fields Dropout Reason and Dose Sequence",
            groups = { "Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_152856_Validate_the_presence_of_fields_Dropout_Reason_and_Dose_Sequence() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(productNameAsReported)).trigger();
        add(new ELEM152856_Impl()).trigger();

    }

}
