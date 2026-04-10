package web.caseintake.intakeitems.ELEM_145590;


import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyMarkAsValidErrorFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.ALL;
import static data.enums.caseintake.ItemsCategory.RECENTLY_VIEWED;

public class MarkAsValidELEM_146603Test extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-146603")})
    @Description("CI | Mark Intake as Valid | Bulk Update | Verify validation message from Recently viewed and All worklist")
    @Test(groups = {"ELEM-146603","Formal", "Regression", "V7.2"})
    public void markAsValidELEM_146603Test() {
        InboxComponentModel intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyMarkAsValidErrorFeature(model1()))
                .add(new VerifyMarkAsValidErrorFeature(model3()))
                .add(new VerifyMarkAsValidErrorFeature(model4()))
                .add(new VerifyMarkAsValidErrorFeature(model7()))
                .add(new VerifyMarkAsValidErrorFeature(model8()))
                .trigger();
        logOut();
        add(new VerifyMarkAsValidErrorFeature(model2()))
                .add(new VerifyAccessToIntakeRecord(intakeItemModel1, true))
                .add(new VerifyAccessToIntakeRecord(intakeItemModel2, true))
                .add(new VerifyMarkAsValidErrorFeature(model5()))
                .add(new VerifyMarkAsValidErrorFeature(model6()))

                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .numberOfRecordToSelect(2)
                .isMarkAsValid(true)
                .errorMessage("Action Not allowed One or more records are not in \"Invalid status\"")
                .category(ALL).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .numberOfRecordToSelect(2)
                .errorMessage("Action Not allowed You are not owner of one or more records.")
                .category(ALL).build();
    }
    private MarkAsValidDto model3(){
        return MarkAsValidDto.builder()
                .isMarkAsValid(true)
                .numberOfRecordToSelect(11)
                .errorMessage("Action Not allowed only 10 records can be selected at a time.")
                .category(ALL).build();
    }
    private MarkAsValidDto model4(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .numberOfRecordToSelect(5)
                .isMarkAsValid(true)
                .errorMessage("Action Not allowed One or more records are not in \"Invalid status\"")
                .category(RECENTLY_VIEWED).build();
    }
    private MarkAsValidDto model5(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .numberOfRecordToSelect(2)
                .errorMessage("Action Not allowed You are not owner of one or more records.")
                .category(RECENTLY_VIEWED).build();
    }
    private MarkAsValidDto model6(){
        return MarkAsValidDto.builder()
                .isMarkAsValid(true)
                .numberOfRecordToSelect(11)
                .errorMessage("Action Not allowed only 10 records can be selected at a time.")
                .category(RECENTLY_VIEWED).build();
    }
    private MarkAsValidDto model7(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(0)
                .isMarkAsValid(true)
                .errorMessage("Please select at least one record.")
                .category(ALL).build();
    }
    private MarkAsValidDto model8(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(0)
                .isMarkAsValid(true)
                .errorMessage("Please select at least one record.")
                .category(RECENTLY_VIEWED).build();
    }
}