package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenPatientRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientProductHistoryFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPatientProductHistoryBlankFieldMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65127"), @TmsLink("ELEM-65303")})
    @Description("MedDRA | 'Patient' -> 'Patient's Product History ' sub-section -> 'Reaction as Reported' / 'Indication as Reported' " +
            "fields populated by selected LLT term after MedDRA manual coding")
    @Test
    public void verifyPatientProductHistoryMedDRAWithBlankFieldTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new VerifyPatientProductHistoryFeature(intake, true, getProductReactionAsReportedModel()))
                .add(new VerifyPatientProductHistoryFeature(intake, true, getProductIndicatorModel()))
                .trigger();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .build();
    }

    private ProductComponentModel getProductIndicatorModel() {
        return ProductComponentModel.builder()
                .indicationAsReported(EventEncodingTerms.FEVER)
                .build();
    }

    private ProductComponentModel getProductReactionAsReportedModel() {
        return ProductComponentModel.builder()
                .reactionAsReported(ProductEncodingTerms.HEADACHE)
                .build();
    }
}