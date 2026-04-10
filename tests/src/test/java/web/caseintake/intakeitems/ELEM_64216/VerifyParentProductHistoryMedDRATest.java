package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.ParentComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillParentComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyParentProductHistoryFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyParentProductHistoryMedDRATest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-64941"), @TmsLink("ELEM-64943")})
    @Test
    public void verifyParentProductHistoryMedDRAWithoutBlankFieldTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillParentComponentFeature(intake, getParentModel()))
                .add(new OpenParentRelatedListFeature(intake))
                .add(new VerifyParentProductHistoryFeature(intake, false, getProductReactionAsReportedModel()))
                .add(new VerifyParentProductHistoryFeature(intake, false, getIndicationAsReportedModel()))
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