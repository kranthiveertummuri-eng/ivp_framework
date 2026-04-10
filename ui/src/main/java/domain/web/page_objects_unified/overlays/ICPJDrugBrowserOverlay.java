package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.IProductFullViewEdit;

import java.util.List;

public interface ICPJDrugBrowserOverlay {


    ICPJDrugBrowserOverlay clickToggleButton();

    ICPJDrugBrowserOverlay verifyMessageOnPopupIfNoRecordsAreFound(String value);

    ICPJDrugBrowserOverlay verifyConfirmationPopUpForm(String value);

    ICPJDrugBrowserOverlay clearJDrugCode();

    ICPJDrugBrowserOverlay clearProductName();

    ICPJDrugBrowserOverlay clearGenericName();

    ICPJDrugBrowserOverlay verifyLabel(String field);

    ICPJDrugBrowserOverlay clickSearch();

    ICPJDrugBrowserOverlay clickSelect();

    ICPJDrugBrowserOverlay clickCloseOnPopUp();

    ICPJDrugBrowserOverlay clickGearIcon();

    ICPJDrugBrowserOverlay confirmSearchWithoutParameters();

    ICPJDrugBrowserOverlay selectDrugByFullProductName(String drugName);

    ICPJDrugBrowserOverlay selectDrugByJdrugCode(String jdrugCode);

    ICPJDrugBrowserOverlay selectFirstFoundDrug();

    ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialDrugCode(String drugCode);

    ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialProductName(String productName);

    ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialGenericName(String genericName);

    ICPJDrugBrowserOverlay clickSubmit();

    ICPJDrugBrowserOverlay clickSkipWHODDEncoding();

    IWhoDrugBrowserOverlay clickProceedWHODDEncoding();

    IProductFullViewEdit confirmProductEncoding();

    ICPJDrugBrowserOverlay setAndSelectInputForJDrugCode(String jDrugCode);

    ICPJDrugBrowserOverlay setJDrugCode(String jdrugCode);

    ICPJDrugBrowserOverlay setProductName(String productName);

    ICPJDrugBrowserOverlay setGenericName(String genericName);

    ICPJDrugBrowserOverlay verifyNamesOfExpectedTableColumnsEqualsObtainedOnUI(List<String> listOfExpectedColumns);

    ICPJDrugBrowserOverlay verifyTableContainsSpecifiedColumns(List<String> listOfSpecifiedColumns);

    ICPJDrugBrowserOverlay verifyTableContainsColumn(String column);

    ICPJDrugBrowserOverlay verifyWHODDEncodingMessage(String message);

    ICPJDrugBrowserOverlay verifyWHODDEncodingButtons();

    ICPJDrugBrowserOverlay verifyTableDoesNotContainColumn(String column);

    ICPJDrugBrowserOverlay verifyLockIconForFieldOnSelectedSectionOfSettingsPopUp(String field);

    ICPJDrugBrowserOverlay moveMandatoryFieldToAvailableSectionAndVerifyThatIsNotMoved(String field);

    ICPJDrugBrowserOverlay moveFieldToSelectedOnAndVerifyThatIsMoved(String field);

    ICPJDrugBrowserOverlay moveFieldToAvailableOnAndVerifyThatIsMoved(String field);

    ICPJDrugBrowserOverlay saveSettings();

    ICPJDrugBrowserOverlay verifyFieldTitlesInResultFooter(List<String> listOfExpectedFieldTitles);

    ICPJDrugBrowserOverlay verifyFieldValuesInResultFooter(List<String> listOfExpectedFieldValues);

    IWhoDrugBrowserOverlay clickReturnToWhoResults();

    ICPJDrugBrowserOverlay verifyJDrugLabelsOnPreviewScreen(List<String> previewScreenLabels);

    ICPJDrugBrowserOverlay verifyWhoDrugLabelsOnPreviewScreen(List<String> previewScreenLabels);
}
