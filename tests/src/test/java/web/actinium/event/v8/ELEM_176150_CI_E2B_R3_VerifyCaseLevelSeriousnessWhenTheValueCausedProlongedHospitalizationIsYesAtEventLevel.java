package web.actinium.event.v8;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.VerifyCaseLevelSeriousnessWhenTheValueCausedProlongedHospitalizationIsYesAtEventLevel_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_176150_CI_E2B_R3_VerifyCaseLevelSeriousnessWhenTheValueCausedProlongedHospitalizationIsYesAtEventLevel extends NoLoginWebTest {

    List<String> labels = List.of(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_A_C.CAUSED_PROLONGED_HOSPITALIZATION__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_A_C.CONGENITAL_ANOMALY_BIRTH_DEFECT__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_SIGNIFICANT__CASE_OVERVIEW__NA.getLocalizedLabel());


    private final E2bDto e2bDto1 = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_176150_1.getName())
            .build();

    private final E2bDto e2bDto2 = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_176150_2.getName())
            .build();

    @TmsLinks({@TmsLink("ELEM-176150")})
    @Test(groups = {"Actinium", "ELEM-176150", "Formal", "V8.2","V8"},
            description = "v8.2 | CI | E2B R3 | Verify system is populating event level Medically Confirm values from incoming XML to events")
    public void ELEM_176150_CI_E2B_R3_VerifyCaseLevelSeriousnessWhenTheValueCausedProlongedHospitalizationIsYesAtEventLevel() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto1)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto1.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(InboxComponentModel.builder().id(TestContext.getIntakeId()).intakeItem(TestContext.getIntakeNumber()).build(),
                AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyCaseLevelSeriousnessWhenTheValueCausedProlongedHospitalizationIsYesAtEventLevel_Impl()).trigger();


        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto2)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto2.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl(labels)).trigger();


    }

}
