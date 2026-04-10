package web.Technetium.Japan.IntakeItem;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.technetium.task.CreateTask;
import domain.web.featuresimpl.technetium.task.ELEM_299876_VerifyTranslationsForTasksAndMilestones_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.TaskComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_299876_VerifyTranslationsForTasksAndMilestones extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private TaskComponentModel taskModel;
    private final String SUBJECT = RandomString.make(5);
    private final String DESCRIPTION = RandomString.make(15);

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_299876_VerifyTranslationsForTasksAndMilestones() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        taskModel =  TaskComponentModel.builder()
                    .subject(SUBJECT)
                    .priority(TaskPriority.HIGH)
                    .description(DESCRIPTION)
                    .build();
    }

    @TmsLinks({@TmsLink("ELEM-129876")})
    @Test(groups = {"ELEM-129876", "Formal", "Smoke", "Japan", "V7"},
            description = "JP : CI : Verify the translations for Tasks and Milestones | Priority, Status picklists , Created By Fields")
    public void ELEM_299876_VerifyTranslationsForTasksAndMilestones() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreateTask(taskModel)).trigger();
        add(new ELEM_299876_VerifyTranslationsForTasksAndMilestones_Impl(taskModel)).trigger();
    }

}
