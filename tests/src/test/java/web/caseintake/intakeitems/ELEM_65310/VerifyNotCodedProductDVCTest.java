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

import static data.enums.caseintake.ProductEncodingTerms.TEST;

public class VerifyNotCodedProductDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68553")})
    @Description("Intake item -> Product has not coded record-> 'Product Name as Reported, Product Name and Generic Name' " +
            "highlighted with the Warning + 'Case Errors / Warnings'")
    @Test
    public void verifyNotCodedProductDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillProductsComponentFeature(intake, getNotCodedProduct()))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, List.of(getProductError()), true))
                .add(new VerifyProductDVCFeature(intake, getNotCodedProductModel(), true))
                .trigger();
    }


    private ProductComponentModel getNotCodedProduct() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .build();
    }

    private ProductComponentModel getNotCodedProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.SUSPECT_PRODUCT_IS_NOT_ENCODED.getName())
                .build();
    }

    private CaseErrorWarningDto getProductError() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.SUSPECT_PRODUCT_IS_NOT_ENCODED.getName())
                .build();
    }

}