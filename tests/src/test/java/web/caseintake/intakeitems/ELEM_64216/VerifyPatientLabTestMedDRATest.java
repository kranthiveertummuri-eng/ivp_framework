package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenPatientRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientLabTestMedDRAFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientLabTestComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientLabTestMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65294"), @TmsLink("ELEM-65295")})
    @Description("MedDRA | 'Patient' -> 'Patient Lab Tests' sub-section -> 'Lab Test Reported' field populated " +
            "by selected LLT term after MedDRA manual coding")
    @Test
    public void verifyPatientLabTestMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillPatientComponentFeature(intake, PatientComponentModel.builder().build()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new VerifyPatientLabTestMedDRAFeature(intake, true, getLabTestModel()))
                .add(new VerifyPatientLabTestMedDRAFeature(intake, false, getLabTestModel()))
                .trigger();
    }

    private PatientLabTestComponentModel getLabTestModel() {
        return PatientLabTestComponentModel.builder()
                .testName(EventEncodingTerms.FEVER)
//                .result(RandomString.make(3))
                .build();
    }

}