package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.CaseDetails;
import data.models.caseintake.ProductComponentModel;
import utils.DateUtil;

import java.util.Collections;
import java.util.List;

public class VerifyProductSectionTranslationButtonFeature extends IntakeRecordBaseFeature implements Feature {


    private final ProductComponentModel productModel;

    public VerifyProductSectionTranslationButtonFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    private final List<String> multilingualFields = List.of(
            "Product Name As Reported",
            "Product Name",
            "Generic Name",
            "Clinical Name",
            "Manufacturer",
            "NDC # or Unique ID",
            "License Country"
    );

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new CaseDetails().clickNewProduct()
                .setProductNameAsReported(productModel.getProductNameAsReported())
                .clickJDrugBrowserIcon()
                .clickSearch()
                .selectDrugByFullProductName(productModel.getProductNameAsReported())
                .clickSkipWHODDEncoding()
                .clickSubmit()
                .confirmProductEncoding()
                .setCountryWhereDrugWasObtained(productModel.getCountryWhereDrugWasObtained())
                .setDrugAuthorizationCountry(productModel.getDrugAuthorizationCountry())
                .setActionTaken(productModel.getActionTaken())
                .setNdcOrUniqueId(productModel.getNdcOrUniqueID())
                .enterFirstDose(DateUtil.convertToDateTimeInputFormat(productModel.getFirstDoseDateTime()))
                .enterLastDose(DateUtil.convertToDateTimeInputFormat(productModel.getLastDoseDateTime()))
                .clickSave()
                .clickOnProductInGrid(productModel.getProductNameAsReported())
                .verifyTranslationButtonIsVisible(false)
                .clickOnTranslationButton()
                .verifyTranslationButtonIsVisible(true)
                .verifyTranslatedFields(multilingualFields)
                .clickOnTranslationButton()
                .verifyTranslatedFields(Collections.emptyList())
                .verifyProductNameAsReported(productModel.getProductNameAsReported())
                .verifyDrugAuthorization(productModel.getDrugAuthorizationCountry())
                .verifyCountryWhereDrugobtained(productModel.getCountryWhereDrugWasObtained())
                .verifyActionTaken(productModel.getActionTaken())
                .verifyFirstDoseDate(DateUtil.convertToDateTimeNumericFormat(productModel.getFirstDoseDateTime()))
                .verifyLastDoseDate(DateUtil.convertToDateTimeNumericFormat(productModel.getLastDoseDateTime()))
                .verifyNdcOrUniqueID(productModel.getNdcOrUniqueID());
    }
}
