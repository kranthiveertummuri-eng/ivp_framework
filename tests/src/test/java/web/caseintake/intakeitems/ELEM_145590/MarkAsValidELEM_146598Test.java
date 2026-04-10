package web.caseintake.intakeitems.ELEM_145590;


import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyMarkAsValidErrorFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.ARCHIVED;
import static data.enums.caseintake.ItemsCategory.GENERAL;

public class MarkAsValidELEM_146598Test extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-146598")})
    @Description("CI | Mark Intake as Valid | Bulk Update | Verify validation message from General and Archive Worklist")
    @Test(groups = {"ELEM-146598","Formal", "Regression", "V7.2"})
    public void markAsValidELEM_146598Test() {
        InboxComponentModel intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyMarkAsValidErrorFeature(model1()))
                .add(new VerifyMarkAsValidErrorFeature(model2()))
                .add(new VerifyMarkAsValidErrorFeature(model3()))
                .add(new VerifyMarkAsValidErrorFeature(model4()))
                .add(new VerifyMarkAsValidErrorFeature(model5()))
                .add(new VerifyMarkAsValidErrorFeature(model6()))
                .trigger();
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .numberOfRecordToSelect(2)
                .isMarkAsValid(true)
                .errorMessage("Action Not allowed One or more records are not in \"Invalid status\"")
                .category(GENERAL).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .user(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .isMarkAsValid(true)
                .numberOfRecordToSelect(2)
                .errorMessage("Action Not allowed You are not owner of one or more records.")
                .category(GENERAL).build();
    }
    private MarkAsValidDto model3(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(0)
                .isMarkAsValid(true)
                .errorMessage("Please select at least one record.")
                .category(GENERAL).build();
    }
    private MarkAsValidDto model4(){
        return MarkAsValidDto.builder()
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .numberOfRecordToSelect(2)
                .isMarkAsValid(true)
                .errorMessage("Action Not allowed One or more records are not in \"Invalid status\"")
                .category(ARCHIVED).build();
    }
    private MarkAsValidDto model5(){
        return MarkAsValidDto.builder()
                .user("QU_BU_US_GBL")
                .isMarkAsValid(true)
                .numberOfRecordToSelect(2)
                .errorMessage("Action Not allowed You are not owner of one or more records.")
                .category(ARCHIVED).build();
    }
    private MarkAsValidDto model6(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(0)
                .isMarkAsValid(true)
                .errorMessage("Please select at least one record.")
                .category(ARCHIVED).build();
    }
}