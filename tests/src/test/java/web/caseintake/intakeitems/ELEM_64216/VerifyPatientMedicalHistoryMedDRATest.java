package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenPatientRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientMedicalHistoryFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientMedicalHistoryMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65300"), @TmsLink("ELEM-65301")})
    @Description("MedDRA | 'Patient' -> 'Patient’s Medical History' sub-section -> 'Condition as Reported' field value " +
            "entered by User is not overwritten after MedDRA manual coding")
    @Test
    public void verifyPatientMedicalHistoryMedDRAFieldTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new VerifyPatientMedicalHistoryFeature(intake, true, getConditionAsReportedModel()))
                .add(new VerifyPatientMedicalHistoryFeature(intake, false, getConditionAsReportedModel()))
                .trigger();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .build();
    }

    private ProductComponentModel getConditionAsReportedModel() {
        return ProductComponentModel.builder()
                .conditionAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}