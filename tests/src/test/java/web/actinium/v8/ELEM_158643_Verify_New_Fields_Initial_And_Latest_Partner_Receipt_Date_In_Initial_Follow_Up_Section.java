package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158643_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_158643_Verify_New_Fields_Initial_And_Latest_Partner_Receipt_Date_In_Initial_Follow_Up_Section extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158643_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now())
                .manufacturerReceiptDate(LocalDate.now())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158643")})
    @Test(description = "V8 | CI | Verify New fields are available in \"Initial / Follow Up\" section - Initial and Latest Partner Receipt Date",
            groups = {"Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_158643_Verify_New_Fields_Initial_And_Latest_Partner_Receipt_Date_In_Initial_Follow_Up_Section() {


        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.US_GLOBAL_INTAKE_USER_1, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM158643_Impl()).trigger();


    }

}
