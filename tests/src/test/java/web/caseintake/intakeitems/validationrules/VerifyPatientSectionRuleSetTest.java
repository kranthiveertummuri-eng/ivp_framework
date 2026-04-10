package web.caseintake.intakeitems.validationrules;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.DateHelper;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientSectionRuleSetTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-43753")})
    @Description("Check following validation rule sets for Patient Section on Intake CSR Form")
    @Issue("ELEM-57105")
    @Test(enabled = false)
    public void verifyPatientSectionRuleSetTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new EditInitialFollowUpFeature(intake, getModelUpdateCRD()))
                .add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new FillPatientComponentFeature(intake, getInitialPatientModel()))
                .add(new EditPatientComponentFeature(intake, getVerifiedPatientModel()))
                .add(new VerifyPatientSectionWarningsFeature(intake, getVerifiedPatientModel()))
                .trigger();
    }

    private InitialFollowUpComponentModel getModelUpdateCRD() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastTwoDays())
                .centralReceiptDate(DateHelper.getPastTwoDays())
                .manufacturerReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .startDate(DateHelper.getCurrentDateFormatDMY())
                .build();
    }

    private PatientComponentModel getInitialPatientModel() {
        return PatientComponentModel.builder()
                .dateOfBirth(DateHelper.getPastDateFormatDMY())
                .build();
    }

    private PatientComponentModel getVerifiedPatientModel() {
        return PatientComponentModel.builder()
                .age(12)
                .build();
    }

}