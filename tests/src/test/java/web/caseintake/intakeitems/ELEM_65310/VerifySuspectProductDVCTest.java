package web.caseintake.intakeitems.ELEM_65310;

import data.enums.caseintake.CaseErrors;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductUsingManualBrowserFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseErrorComponentValidationRulesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductDVCFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.ACAM2000;

public class VerifySuspectProductDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68428")})
    @Description("Intake item -> Product encoded via 'WHO Drug dictionary'-> Product Type is 'Suspect' -> " +
            "'Product Name as Reported' highlighted with the Warning + 'Case Errors / Warnings'")
    @Test(enabled = false)
    public void verifySuspectProductDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getReported()))
                .add(new FillProductUsingManualBrowserFeature(intake, getWDBProduct(), false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, List.of(getSuspectProductError()), true))
                .add(new VerifyProductDVCFeature(intake, getSuspectProductModel(), true))
                .trigger();
    }

    private ReportersComponentModel getReported() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(CountrySnowflake.US)
                .build();
    }

    private ProductComponentModel getWDBProduct() {
        return ProductComponentModel.builder()
                .productNameAsReported(ACAM2000)
                .build();
    }

    private ProductComponentModel getSuspectProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReportedDVC(CaseErrors.SUSPECT_PRODUCT_IS_NOT_SELECTED.getName())
                .build();
    }

    private CaseErrorWarningDto getSuspectProductError() {
        return CaseErrorWarningDto.builder()
                .section("Product")
                .message(CaseErrors.SUSPECT_PRODUCT_IS_NOT_SELECTED.getName())
                .build();
    }

}