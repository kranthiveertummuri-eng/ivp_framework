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

public class VerifyProductNameAsReportedDVCTEst extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68424")})
    @Description("Intake item -> Product record with blank 'Product Name as Reported' field -> 'Product Name as Reported'" +
            " highlighted with the Warning + 'Case Errors / Warnings'")
    @Test
    public void verifyProductNameAsReportedDVCTEst() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillProductsComponentFeature(intake, getProductNotCoded()))
             //   .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, List.of(getProductNameBlank()), true))
                .add(new VerifyProductDVCFeature(intake, getProductBlankModel(), true))
//                .add(new VerifyProductDVCFeature(intake, getProductMissingDetailsModel(), false))
//                .add(new VerifyProductDVCFeature(intake, getProductMissingMissingMandatoryInformationModel(), false))
                .trigger();
    }

    private ProductComponentModel getProductNotCoded() {
        return ProductComponentModel.builder()
                .build();
    }

    private ProductComponentModel getProductBlankModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.PRODUCT_NAME_AS_REPORTED_BLANK.getName())
                .build();
    }

    private ProductComponentModel getProductMissingDetailsModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.RECORD_MISSING_DETAILS.getName())
                .build();
    }

    private ProductComponentModel getProductMissingMissingMandatoryInformationModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.RECORD_MISSING_DETAILS.getName())
                .build();
    }


    private CaseErrorWarningDto getRecordMissingDetails() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.RECORD_MISSING_DETAILS.getName())
                .build();
    }

    private CaseErrorWarningDto getMissingMandatoryDetails() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.MISSING_MANDATORY_PRODUCT_INFORMATION.getName())
                .build();
    }

    private CaseErrorWarningDto getProductNameBlank() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.PRODUCT_NAME_AS_REPORTED_BLANK.getName())
                .build();
    }

    private List<CaseErrorWarningDto> getErrorList() {
        return List.of(getRecordMissingDetails(), getMissingMandatoryDetails());
    }

}