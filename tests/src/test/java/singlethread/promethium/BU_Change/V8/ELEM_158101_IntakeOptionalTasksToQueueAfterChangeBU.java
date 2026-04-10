package singlethread.promethium.BU_Change.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.TaskComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyAssigneeColumnValue;
import domain.web.featuresimpl.caseintake.task.CreateTaskCI;
import domain.web.featuresimpl.caseintake.task.VerifyTaskOwnerCIFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Map;

import static data.constans.UIStrings.DESCRIPTION;

@Listeners(utils.TestListener.class)
public class ELEM_158101_IntakeOptionalTasksToQueueAfterChangeBU extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;
    private TaskComponentModel taskModel1, taskModel2;
    private final String Subject1 = RandomString.make(5);
    private final String Subject2 = RandomString.make(5);

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158101_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(UIStrings.AUTO_BU_ASSIGNED_EU_CI)
                .build();

        taskModel1 =  TaskComponentModel.builder()
                .subject(Subject1)
                .priority(TaskPriority.HIGH)
                .description(DESCRIPTION)
                .build();

        taskModel2 =  TaskComponentModel.builder()
                .subject(Subject2)
                .priority(TaskPriority.HIGH)
                .description(DESCRIPTION)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158101")})
    @Test(groups = {"ELEM-158101", "Formal", "FormalV8", "V8"}, description = "Security | CI -Intake BU Assignment | Verify System should reassign all related optional tasks to the selected BU queue.")
    public void ELEM_158101() {

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.US_GLOBAL_INTAKE_USER_1, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new CreateTaskCI(taskModel1)).trigger();
        add(new CreateTaskCI(taskModel2)).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW.getName())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.MULTI_BU_GEN_EU_GBL_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
        add(new SearchForIntakeFeature(TestContext.getIntakeNumber(), ItemsCategory.GENERAL, true)).trigger();
        add(new VerifyAssigneeColumnValue(Map.of(TestContext.getIntakeNumber(), AppUserGroup.QU_SAFETY_INTAKE.getName()))).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyTaskOwnerCIFeature(Subject1,AppUserGroup.QU_SAFETY_INTAKE.getName())).trigger();
        add(new VerifyTaskOwnerCIFeature(Subject2,AppUserGroup.QU_SAFETY_INTAKE.getName())).trigger();
    }
}
