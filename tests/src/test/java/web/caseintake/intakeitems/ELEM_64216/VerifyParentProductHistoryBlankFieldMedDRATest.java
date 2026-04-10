package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.ParentComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillParentComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyParentProductHistoryFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyParentProductHistoryBlankFieldMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65145"), @TmsLink("ELEM-65143")})
    @Description("MedDRA | 'Parent -> 'Parent's Product History ' sub-section -> 'Indication as Reported' " +
            "/ Reaction as Reported field value entered by User is not overwritten after MedDRA manual coding")
    @Test
    public void verifyParentProductHistoryMedDRAWithBlankFieldTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillParentComponentFeature(intake, getParentModel()))
                .add(new OpenParentRelatedListFeature(intake))
                .add(new VerifyParentProductHistoryFeature(intake, true, getProductReactionAsReportedModel()))
                .add(new VerifyParentProductHistoryFeature(intake, true, getIndicationAsReportedModel()))
                .trigger();
    }

    private ParentComponentModel getParentModel() {
        return ParentComponentModel.builder()
                .build();
    }

    private ProductComponentModel getProductReactionAsReportedModel() {
        return ProductComponentModel.builder()
                .reactionAsReported(ProductEncodingTerms.HEADACHE)
                .build();
    }

    private ProductComponentModel getIndicationAsReportedModel() {
        return ProductComponentModel.builder()
                .indicationAsReported(ProductEncodingTerms.HEADACHE)
                .build();
    }
}