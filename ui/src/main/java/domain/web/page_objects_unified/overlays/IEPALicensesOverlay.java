package domain.web.page_objects_unified.overlays;


import domain.web.page_objects_unified.pages.IEventProductAssessmentFullView;

import java.util.List;

public interface IEPALicensesOverlay {

    IEPALicensesOverlay verifySaveAndCancelButtonsAndClick(String button);

    IEPALicensesOverlay verifyAllListednessPicklistValue(String value);

    IEPALicensesOverlay verifyAllJustificationPicklistValue(String value);

    IEPALicensesOverlay verifyAllJustificationTextValue(String value);

    IEPALicensesOverlay verifyParentDataSheetValuesInLicenseModelTable(List<String> value);

    IEPALicensesOverlay verifyParentDataSheetValuesInLicenseModelTable(List<String> values, List<String> countryToRemove);

    IEPALicensesOverlay verifyAllParentDataSheetValuesAreEditable();

    IEPALicensesOverlay verifyListednessPicklistValue(String country, String value);

    IEPALicensesOverlay verifyJustificationPicklistValue(String country, String value);

    IEPALicensesOverlay verifyJustificationTextValue(String country, String value);

    IEPALicensesOverlay verify_Listedness_Justification_JustificationText_Are_Editable(String country);

    IEPALicensesOverlay enterListednessPicklistValue(String country, String value);



    IEPALicensesOverlay verifyNonEditableFields(String... labels);

    IEPALicensesOverlay enterJustificationTextValue(String country, String value);

    IEPALicensesOverlay enterJustificationPicklistValue(String country, String value);


    IEventProductAssessmentFullView closeLicenseModelWindow();

    IEPALicensesOverlay verifyLicenseModelHeaders(List<String> headers);

    IEPALicensesOverlay verifyJustificationTextErrorMessage(boolean status);
}
