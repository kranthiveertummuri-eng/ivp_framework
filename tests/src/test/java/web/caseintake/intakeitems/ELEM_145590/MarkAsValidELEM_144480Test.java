package web.caseintake.intakeitems.ELEM_145590;


import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.constans.UIStrings;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.intakeitems.SearchBulkIntakeAndHeaderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkMarkAsValidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class MarkAsValidELEM_144480Test extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-144480")})
    @Description("CI | Mark Intake as Valid | Bulk Update | Select 'Other' justification while marking intake from Invalid to Valid for 10 records")
    @Test(groups = {"ELEM-144480","Formal", "Regression", "SanityV7", "V7.2"})
    public void markAsValidELEM_144480Test() {
        add(new VerifyBulkMarkAsValidFeature(model1()))
                .add(new VerifyBulkMarkAsValidFeature(model2()))
                .add(new VerifyBulkMarkAsValidFeature(model3()))
                .add(new SearchBulkIntakeAndHeaderFeature(true,IntakeValues()))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList()))
                .trigger();
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(10)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(false)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .category(INVALID).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(10)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .clickCancel(true)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .validReason(InboxValidReason.OTHER)
                .category(INVALID).build();
    }
    private MarkAsValidDto model3(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(10)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(true)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .validReason(InboxValidReason.OTHER)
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
                UIStrings.JUSTIFICATION);
    }
}