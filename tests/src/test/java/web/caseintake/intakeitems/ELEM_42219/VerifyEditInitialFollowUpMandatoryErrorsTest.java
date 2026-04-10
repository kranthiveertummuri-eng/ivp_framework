package web.caseintake.intakeitems.ELEM_42219;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyEditInitialFollowUpMandatoryFieldsFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyEditInitialFollowUpMandatoryErrorsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-43155")})
    @Description("Verify that user is able to see error message for mandatory fields on editing Intake item")
    @Test
    public void verifyEditInitialFollowUpMandatoryErrorsTest() {
        add(new VerifyEditInitialFollowUpMandatoryFieldsFeature(getCurrentModel(), getEmptyModel(), getLessCentralDateModel(), getFutureCentralDateModel()))
                .trigger();
    }

    private InitialFollowUpComponentModel getCurrentModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private InitialFollowUpComponentModel getEmptyModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate("")
                .centralReceiptDate("")
                .build();
    }

    private InitialFollowUpComponentModel getLessCentralDateModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastTwoDays())
                .build();
    }

    private InitialFollowUpComponentModel getFutureCentralDateModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getFutureDate())
                .build();
    }
}