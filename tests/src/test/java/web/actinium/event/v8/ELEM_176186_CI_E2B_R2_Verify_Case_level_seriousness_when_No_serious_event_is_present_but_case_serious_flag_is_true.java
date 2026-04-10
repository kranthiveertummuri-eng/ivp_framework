package web.actinium.event.v8;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.EventComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_Case_level_seriousness_when_No_serious_event_is_present_but_case_serious_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_176186_CI_E2B_R2_Verify_Case_level_seriousness_when_No_serious_event_is_present_but_case_serious_flag_is_true extends NoLoginWebTest {

    List<String> labels = List.of(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__CASE_OVERVIEW__NA.getLocalizedLabel());

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_176186.getName())
            .build();

   public EventComponentModel event;
    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        event  = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.COLD)
                .causedProlongedHospitalizationBoolean(true)
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-176186")})
    @Test(groups = {"Actinium", "ELEM-176186", "Formal", "V8.2","V8"},
            description = "Verify Case level seriousness when No serious event is present but case serious flag is true")
    public void ELEM_176186_CI_E2B_R2_Verify_Case_level_seriousness_when_No_serious_event_is_present_but_case_serious_flag_is_true() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl(labels)).trigger();
        add(new Verify_Case_level_seriousness_when_No_serious_event_is_present_but_case_serious_Impl()).trigger();
    }
}