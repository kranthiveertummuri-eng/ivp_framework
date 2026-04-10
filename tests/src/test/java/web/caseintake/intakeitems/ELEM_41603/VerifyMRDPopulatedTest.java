package web.caseintake.intakeitems.ELEM_41603;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditInitialFollowUpFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyMRDPopulatedTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-43170"))
    @Description("Intake record created manually AND Manufacturer Receipt Date (MRD) field populated automatically")
    @Test
    public void verifyMRDPopulatedTest() {
        add(new CreateIntakeManuallyFeature(getIntakeModel()))
                .trigger();

        InboxComponentModel intakeItemModel = getUpdatedIntakeModel();
        add(new EditInitialFollowUpFeature(intakeItemModel, getModelUpdateMRD()))
                .add(new VerifyInitialFollowUpFieldsFeature(intakeItemModel, getModelLRD()))
                .add(new EditInitialFollowUpFeature(intakeItemModel, getModelUpdateLRD()))
                .add(new VerifyInitialFollowUpFieldsFeature(intakeItemModel, getModelToVerify()))
                .add(new EditInitialFollowUpFeature(intakeItemModel, getBlankMRD()))
                .add(new VerifyInitialFollowUpFieldsFeature(intakeItemModel, getModelToVerify()))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getIntakeModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .centralReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private InitialFollowUpComponentModel getModelUpdateMRD() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate(DateHelper.getFutureDate())
                .build();
    }

    private InitialFollowUpComponentModel getModelLRD() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private InitialFollowUpComponentModel getModelUpdateLRD() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastTwoDays())
                .build();
    }

    private InitialFollowUpComponentModel getBlankMRD() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate("")
                .build();
    }

    private InitialFollowUpComponentModel getModelToVerify() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastTwoDays())
                .build();
    }
}