package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenPatientRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPriorVaccineRelatedAdverseEventFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientVaccineRelatedAdverseEventMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65298"), @TmsLink("ELEM-65299")})
    @Description("MedDRA | 'Patient' -> 'Prior Vaccine related Adverse Events' sub-section -> 'AE as reported' field " +
            "populated by selected LLT term after MedDRA manual coding")
    @Test
    public void verifyPatientVaccineRelatedAdverseEventMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new FillProductsComponentFeature(intake, getProductModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new VerifyPriorVaccineRelatedAdverseEventFeature(intake, true, getAEAsReportedModel()))
                .add(new VerifyPriorVaccineRelatedAdverseEventFeature(intake, false, getAEAsReportedModel()))
                .trigger();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .build();
    }

    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productIndicator(ProductIndicatorSnowflake.VACCINE)
                .build();
    }

    private ProductComponentModel getAEAsReportedModel() {
        return ProductComponentModel.builder()
                .AEAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}