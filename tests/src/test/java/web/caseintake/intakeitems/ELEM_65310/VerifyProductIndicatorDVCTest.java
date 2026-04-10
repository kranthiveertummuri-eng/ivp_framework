package web.caseintake.intakeitems.ELEM_65310;

import data.enums.caseintake.CaseErrors;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseErrorComponentValidationRulesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductDVCFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class VerifyProductIndicatorDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-69835")})
    @Description("Intake item -> Product record has value NONE for the 'Product Indicator' or 'Product type' field -> " +
            "'Product Indicator' or 'Product type' should be highlighted with the Warning + 'Case Errors / Warnings'")
    @Test
    public void verifyProductIndicatorDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillProductsComponentFeature(intake, getNonePIProduct()))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, List.of(getProductError()), true))
                .add(new VerifyProductDVCFeature(intake, getPIProductModel(), true))
                .trigger();
    }


    private ProductComponentModel getNonePIProduct() {
        return ProductComponentModel.builder()
                .build();
    }

    private ProductComponentModel getPIProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.PRODUCT_NAME_AS_REPORTED_BLANK.getName())
                .build();
    }

    private CaseErrorWarningDto getProductError() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.PRODUCT_NAME_AS_REPORTED_BLANK.getName())
                .build();
    }

}