package web.caseintake.intakeitems.ELEM_41603;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFutureErrorFeature;
import helpers.DateHelper;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyFutureErrorMRDTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-43223"))
    @Description("Intake record created manually AND in MRD field enter date -> the system date and click Save")
    @Test(enabled = false)
    public void verifyFutureErrorMRDTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyInitialFollowUpFutureErrorFeature(intakeItemModel, getModelUpdateMRD()))
                .trigger();
    }

    private InitialFollowUpComponentModel getModelUpdateMRD() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate(DateHelper.getFutureDate())
                .build();
    }
}