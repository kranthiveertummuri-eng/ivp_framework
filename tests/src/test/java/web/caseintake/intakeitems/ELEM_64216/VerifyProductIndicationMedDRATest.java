package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenProductInformationSubTaskFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductIndicatorFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyProductIndicationMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-64791"), @TmsLink("ELEM-64894")})
    @Description("MedDRA | 'Products' section -> 'Product Indication' sub-section -> 'Indication as Reported' value " +
            "should not be replace/removed after MedDRA manual coding")
    @Test
    public void verifyProductIndicationMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillProductsComponentFeature(intake, getProductModel()))
                .add(new OpenProductInformationSubTaskFeature(intake, getProductModel()))
                .add(new VerifyProductIndicatorFeature(intake, false, getProductIndicatorModel()))
                .add(new VerifyProductIndicatorFeature(intake, true, getProductIndicatorModel()))
                .trigger();
    }

    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productType(ProductTypeSnowflake.COMPANY_SUSPECT)
                .build();
    }

    private ProductComponentModel getProductIndicatorModel() {
        return ProductComponentModel.builder()
                .indicationAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}