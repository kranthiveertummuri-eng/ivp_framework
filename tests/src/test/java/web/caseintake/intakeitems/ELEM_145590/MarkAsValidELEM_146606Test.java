package web.caseintake.intakeitems.ELEM_145590;


import data.constans.UIStrings;
import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class MarkAsValidELEM_146606Test extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-146606")})
    @Description("CI | Mark Intake as Valid | Bulk Update | Select 'Additional Information Received' justification while marking intake from Invalid to Valid for more than 1 record")
    @Test(groups = {"ELEM-146606","Formal", "Regression", "SmokeV7", "V7.2"})
    public void markAsValidELEM_146606Test() {
        InboxComponentModel intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, false))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, false))
                .add(new VerifyBulkMarkAsValidFeature(model1()))
                .add(new VerifyBulkMarkAsValidFeature(model2()))
                .add(new VerifyBulkMarkAsValidFeature(model3()))
                .add(new SearchBulkIntakeAndHeaderFeature(true, IntakeValues()))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList()))
                .trigger();
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(2)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(false)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .category(INVALID).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(2)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .clickCancel(true)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .validReason(InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED)
                .category(INVALID).build();
    }
    private MarkAsValidDto model3(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(2)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .validReason(InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED)
                .category(INVALID).build();
    }
    private InboxComponentModel IntakeValues(){
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS).build();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Assignee",
                "Source of Case",
                "Status",
                "E2B Form Type",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Justification");
    }
}