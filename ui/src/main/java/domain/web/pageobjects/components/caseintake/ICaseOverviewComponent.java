package domain.web.pageobjects.components.caseintake;

import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseClassificationValues;
import data.picklists.CountrySnowflake;
import data.enums.caseprocessing.ArchiveCPJustification;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay;
import domain.web.page_objects_unified.overlays.INoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;

import java.util.List;

public interface ICaseOverviewComponent<T> {
    
    ICaseOverviewComponent edit();

    IDuplicateSearchComponent clickOnDuplicateSearch();

    IIntakeItemRecordPage save();

    IIntakeItemRecordPage cancel();

    ICaseOverviewComponent verifyInvalidJustificationEnabled(boolean isEnabled);

    ICaseOverviewComponent verifyInvalidCaseDescriptionEnabled(boolean isEnabled);

    ICaseOverviewComponent chooseCaseType(String caseTypeItem);

    ICaseOverviewComponent chooseCaseCategory(CaseCategorySnowflake caseCategoryItem);

    ICaseOverviewComponent checkOverrideCaseSeriousness(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent checkMedicallySignificant(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent selectCaseValidity(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent fillInvalidJustificationReason(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent fillInvalidCaseDescription(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent fillCountryOfIncidence(CountrySnowflake country);

    ICaseOverviewComponent fillLocalReceiptDate(CaseComponentModel lrd);

    ICaseOverviewComponent fillCentralReceiptDate(CaseComponentModel crd);

    ICaseOverviewComponent verifyInvalidCaseDescriptionFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyCountryOfIncidenceFilled(CountrySnowflake country);

    ICaseOverviewComponent verifyCaseCategoryFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyCaseTypeFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyCaseValidityFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyMedicallyCondirmedFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyCaseCausalityFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifycaseListednessFilled(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyEditButtonVisible(boolean isVisible);

    ICaseOverviewComponent verifyDuplicateSearchButtonEnabled(boolean isEnabled);

    ICaseOverviewComponent verifyEditButtonEnabled(boolean isEnabled);

    ICaseOverviewComponent verifyCOIErrorMessageDisplayed(boolean isDisplayed, String country);

    ICaseOverviewComponent fillJustificationForOverridingCaseSeriousness(String reason);

    ICaseOverviewComponent verifyDisabledArchiveFields();

    ICaseOverviewComponent selectCaseArchive(ArchiveCPJustification archiveJustification);

    ICaseOverviewComponent fillCaseArchiveJustificationOther(String archiveJustification);

    ICaseOverviewComponent verifyArchiveError();

    ICaseOverviewComponent selectAggregateReportingValue(String aggregateReporting);

    ICaseOverviewComponent isWarningSeriosnessMessageDisplayed(boolean isDisplayed);

    INoticeOverlay clickSeriosnessMenuButton();

    ICaseOverviewComponent isCheckboxExist(CaseEventOverlay.CaseEventOverlayFields checkbox, boolean isExist);

    ICaseOverviewComponent verifyOtherSeriousCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyInterventionRequiredCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyCaseSeriousCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyDeathRequiredCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyHospitalizationCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyMedicallySignificantCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyDisablingCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyLifeThreateningCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyCongenitalAnomalyCheckbox(boolean isChecked);

    ICaseOverviewComponent verifyManufacturerReceiptDate(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent verifyCaseListedness(CaseComponentModel caseOverviewModel);

    ICaseOverviewComponent selectCaseClassification(List<CaseClassificationValues> dropDownValues);
    ICaseOverviewComponent selectAllCaseClassification();
    ICaseOverviewComponent deSelectAllCaseClassification();
    IIntakeItemRecordPage verifyCaseClassification(List<CaseClassificationValues> selectedValues);
    ICaseOverviewComponent cpEdit();

    ICaseOverviewComponent verifyTranslationOnDisplayed(boolean isDisplayed);

    ICaseOverviewComponent verifyTranslationOffDisplayed(boolean isDisplayed);

    ICaseOverviewComponent clickOnTranslationOn();

    ICaseOverviewComponent clickOnTranslationOff();
    ICaseOverviewComponent verifyJustificationOnTranslation(boolean isDisplayed);
    ICaseOverviewComponent verifyMRDOnTranslation(boolean isDisplayed);

    ICaseOverviewComponent fillJustificationOnTranslation(String justification);

    ICaseOverviewComponent fillMRDOnTranslation(String mrd);
}
