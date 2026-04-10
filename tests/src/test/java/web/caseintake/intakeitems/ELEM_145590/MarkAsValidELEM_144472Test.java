package web.caseintake.intakeitems.ELEM_145590;


import data.dto.MarkAsValidDto;
import data.enums.AppUser;
import data.constans.UIStrings;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkMarkAsValidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyMarkAsValidErrorFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.INVALID;

public class MarkAsValidELEM_144472Test extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-144472")})
    @Description("CI | Mark Intake as Valid | Bulk Update | Intake records are updated to Valid from Invalid status directly from Invalid worklist")
    @Test(groups = {"ELEM-144472","Formal", "Regression", "SanityV7", "V7.2"})
    public void markAsValidELEM_144472Test() {
        add(new VerifyMarkAsValidErrorFeature(model1()))
                .add(new VerifyMarkAsValidErrorFeature(model2()))
                .add(new VerifyBulkMarkAsValidFeature(model3()))
                .trigger();
    }
    private MarkAsValidDto model1(){
        return MarkAsValidDto.builder()
                .isMarkAsValid(true)
                .numberOfRecordToSelect(11)
                .errorMessage("Action Not allowed only 10 records can be selected at a time.")
                .category(INVALID).build();
    }
    private MarkAsValidDto model2(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(0)
                .isMarkAsValid(true)
                .errorMessage("Please select at least one record.")
                .category(INVALID).build();
    }
    private MarkAsValidDto model3(){
        return MarkAsValidDto.builder()
                .numberOfRecordToSelect(10)
                .user(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .isMarkAsValid(false)
                .errorMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .validReason(InboxValidReason.OTHER)
                .category(INVALID).build();
    }
}