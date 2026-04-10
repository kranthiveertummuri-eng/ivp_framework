package web.caseintake.intakeitems.ELEM_61636;

import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventCodingValueFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductCodingValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.TEST;
import static helpers.EnvironmentHelper.ENV;

public class VerifyEventProductFailedCodingSortingOrderTest extends CIBaseWebTest {
    private static String productName = "";

    @TmsLinks({@TmsLink("ELEM-66146"), @TmsLink("ELEM-66148")})
    @Description("Products tab-Verification of sorting order with encoding success/fail")
    @Test
    public void verifyEventProductFailedCodingSortingOrderTest() {
        productName = ENV.getRelease().equalsIgnoreCase("V6") || ENV.getRelease().equalsIgnoreCase("V7") ? "Product Name As Reported" : "Product Name";
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getNotCodedEventModel()))
                .add(new FillProductsComponentFeature(intake, getNotCodedProductModel()))
                .add(new VerifyEventCodingValueFeature(intake, getNotCodedEventModel(), getEventColumnList()))
                .add(new VerifyProductCodingValueFeature(intake, getNotCodedProductModel(), getProductColumnList()))
                .trigger();
    }

    private EventComponentModel getNotCodedEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(TEST)
                .isCoded(false)
                .build();
    }

    private ProductComponentModel getNotCodedProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .isCoded(false)
                .build();
    }

    private List<String> getProductColumnList() {
        return List.of(productName, "Coded", "Product Identifier", "Generic Name", "Product Type");
    }

    private List<String> getEventColumnList() {
        return List.of("Event As Reported", "Coded", "Seriousness", "Start Date", "End Date", "Outcome");
    }
}