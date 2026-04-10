package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIErrors;
import data.enums.caseintake.ProductEncodingTerms;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.constans.UIStrings.*;

public class Verify_DVC_Related_to_new_fields_under_Product_Administration implements Feature {

    String vaccine;
    String CumulativeDoseToFirstEvent;
    String CumulativeDoseToFirstEventUnit;
    String TimeBetweenFirstDosePrimaryEvent;
    String TimeBetweenFirstDosePrimaryEventUnit;
    String TimeBetweenLastDosePrimaryEvent;
    String TimeBetweenLastDosePrimaryEventUnit;
    String GestationPeriodExposure;
    String GestationPeriodExposureUnit;

    List<String> labels;

    @Override
    public void init() {
        vaccine = ProductEncodingTerms.VACCINE;
        CumulativeDoseToFirstEvent = UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel();
        CumulativeDoseToFirstEventUnit = UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel();
        TimeBetweenFirstDosePrimaryEvent = UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel();
        TimeBetweenFirstDosePrimaryEventUnit = UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel().concat(" " + UNIT_WITH_BRACKETS);
        TimeBetweenLastDosePrimaryEvent = UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel();
        TimeBetweenLastDosePrimaryEventUnit = UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel().concat(" " + UNIT_WITH_BRACKETS);
        GestationPeriodExposure = UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel();
        GestationPeriodExposureUnit = UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel().concat(" " + UNIT_WITH_BRACKETS);

        labels = List.of(CumulativeDoseToFirstEvent,CumulativeDoseToFirstEventUnit, TimeBetweenFirstDosePrimaryEvent, TimeBetweenFirstDosePrimaryEventUnit
                , TimeBetweenLastDosePrimaryEvent, TimeBetweenLastDosePrimaryEventUnit, GestationPeriodExposure, GestationPeriodExposureUnit);
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(ProductEncodingTerms.VACCINE)
                .waitUntilDisplayed()
                .setProductNameAsReported(vaccine)
                .setCumulativeDoseToFirstEvent("1")
                .setTimeBetweenFirstDosePrimaryEvent("1")
                .setTimeBetweenLastDosePrimaryEvent("1")
                .setGestationPeriodAtExposure("1")
                .clickSave();
        IProductFullView iProductFullView = UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(vaccine);

        labels.forEach(label -> iProductFullView.verifyWarningMessageForProductAdministrationField(label, String.format(UIErrors.UNIT_ASSOCIATED_ENTERED_BUT_NO_UNIT_IS_SELECTED, label.replace(" [Unit]", "")), true));
        iProductFullView.clickOnEditButtonFullView()
                .selectProductAdminFieldsUnit(CumulativeDoseToFirstEventUnit, "g")
                .selectProductAdminFieldsUnit(TimeBetweenFirstDosePrimaryEventUnit, "Day")
                .selectProductAdminFieldsUnit(TimeBetweenLastDosePrimaryEventUnit, "Day")
                .selectProductAdminFieldsUnit(GestationPeriodExposureUnit, "Days")
                .clickSaveButtonFullViewEdit();
        labels.forEach(label -> iProductFullView.verifyWarningMessageForProductAdministrationField(label, String.format(UIErrors.UNIT_ASSOCIATED_ENTERED_BUT_NO_UNIT_IS_SELECTED, label.replace(" [Unit]", "")), false));
        iProductFullView.clickOnEditButtonFullView()
                .clearCumulativeDoseToFirstEvent()
                .clearTimeBetweenFirstDosePrimaryEvent()
                .clearTimeBetweenLastDosePrimaryEvent()
                .clearGestationPeriodAtExposure()
                .clickSaveButtonFullViewEdit();
        labels.forEach(label -> iProductFullView.verifyWarningMessageForProductAdministrationField(label, String.format(UIErrors.UNIT_IS_SELECTED_BUT_VALUE_IS_NOT_ENTERED, label.replace(" [Unit]", "")), true));

        iProductFullView.clickOnEditButtonFullView()
                .setCumulativeDoseToFirstEvent("1")
                .setTimeBetweenFirstDosePrimaryEvent("1")
                .setTimeBetweenLastDosePrimaryEvent("1")
                .setGestationPeriodAtExposure("1")
                .clickSaveButtonFullViewEdit();

        labels.forEach(label -> iProductFullView.verifyWarningMessageForProductAdministrationField(label, String.format(UIErrors.UNIT_IS_SELECTED_BUT_VALUE_IS_NOT_ENTERED, label.replace(" [Unit]", "")), false));

    }
}
