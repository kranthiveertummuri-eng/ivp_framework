package web.caseintake.intakeitems.ELEM_41603;

import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpPatientErrorFeature;
import helpers.DateHelper;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientLesserErrorMRDTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks(@TmsLink("ELEM-43228"))
    @Description("Intake record created manually AND in MRD field enter date -> patient's DOB (date of birth) and click Save")
    @Test(enabled = false)
    public void verifyPatientLesserErrorMRDTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyInitialFollowUpPatientErrorFeature(intakeItemModel, getModelUpdateMRD()))
                .trigger();
    }

    private PatientComponentModel getModel() {
        return PatientComponentModel.builder()
                .dateOfBirth(DateHelper.getCurrentDateFormatDMY())
                .build();
    }

    private InitialFollowUpComponentModel getModelUpdateMRD() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate(DateHelper.getPastTwoDays())
                .build();
    }
}