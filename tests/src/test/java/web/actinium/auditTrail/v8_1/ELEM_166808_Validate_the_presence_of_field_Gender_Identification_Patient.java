package web.actinium.auditTrail.v8_1;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.implementation.bytecode.constant.TextConstant;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;
import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;



    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166808_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166808")})
    @Test(description = " V8 | CI | Verify the presence of field Gender Identification ",
            groups = { "Actinium_Formal"})

    public void ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl(TestContext.getIntakeNumber())).trigger();




    }
}
