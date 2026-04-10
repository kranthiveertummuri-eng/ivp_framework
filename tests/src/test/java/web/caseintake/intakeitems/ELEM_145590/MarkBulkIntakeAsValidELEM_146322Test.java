package web.caseintake.intakeitems.ELEM_145590;


import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyMarkAsValidErrorFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.INVALID;

public class MarkBulkIntakeAsValidELEM_146322Test extends CIBaseWebTest {
    InboxComponentModel intakeItemModel;
    @TmsLinks({@TmsLink("ELEM-146322")})
    @Description("CI | Mark Intake as Valid | Bulk Update | When Owner of intake != Logged in user for 1 or more Record")
    @Test(groups = {"ELEM-146322","Formal", "Regression", "V7.2"})
    public void markBulkIntakeAsValidELEM_146322Test() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, false))
                .add(new VerifyMarkAsValidErrorFeature(model1()))
                .add(new VerifyMarkAsValidErrorFeature(model2()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .user(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .numberOfRecordToSelect(1)
                .isMarkAsValid(false)
                .category(INVALID).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .numberOfRecordToSelect(4)
                .errorMessage("Action Not allowed You are not owner of one or more records.")
                .category(INVALID).build();
    }
}