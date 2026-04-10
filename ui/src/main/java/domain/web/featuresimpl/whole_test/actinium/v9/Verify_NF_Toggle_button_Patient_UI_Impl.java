package domain.web.featuresimpl.whole_test.actinium.v9;

import data.picklists.NullFlavor;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.*;

import java.util.List;
import java.util.Map;

import static data.constans.UIStrings.*;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.*;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class Verify_NF_Toggle_button_Patient_UI_Impl implements Feature {

    Map<String, List<String>> prefix = Map.of(PREFIX__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_5.getValues());
    Map<String, List<String>> firstName = Map.of(FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_5.getValues());
    Map<String, List<String>> middleName = Map.of(MIDDLE_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_7.getValues());
    Map<String, List<String>> lastName = Map.of(LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_7.getValues());
    Map<String, List<String>> streetAddress = Map.of(STREET_ADDRESS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_7.getValues());
    Map<String, List<String>> city = Map.of(CITY__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_7.getValues());
    //    Map<String, List<String>> state = Map.of(STATE_OR_PROVINCE__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_8.getValues());
    Map<String, List<String>> county = Map.of(COUNTY__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_8.getValues());
    Map<String, List<String>> country = Map.of(COUNTRY__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_8.getValues());
    Map<String, List<String>> postalCode = Map.of(POSTAL_CODE__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_5.getValues());
    Map<String, List<String>> phoneNumber = Map.of(PHONE_NUMBER__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_5.getValues());
    Map<String, List<String>> emailAddress = Map.of(EMAIL_ADDRESS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_5.getValues());
    Map<String, List<String>> ageGroup = Map.of(AGE_GROUP__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_8.getValues());
    Map<String, List<String>> pregnantAtTimeOfVaccination = Map.of(PREGNANT_AT_TIME_OF_VACCINATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), NullFlavor.NF_SET_9.getValues());

    List<Map<String, List<String>>> PatientDetails = List.of(country, prefix, firstName, middleName, lastName, streetAddress, city, county, postalCode, phoneNumber, emailAddress, ageGroup, pregnantAtTimeOfVaccination);

    Map<String, List<String>> productName = Map.of(PRODUCT_NAME__PATIENT__PATIENTS_VACCINE_HISTORY.getLocalizedLabel(), NullFlavor.NF_SET_1.getValues());
    Map<String, List<String>> vaccinationDate = Map.of(VACCINATION_DATE__PATIENT__PATIENTS_VACCINE_HISTORY.getLocalizedLabel(), NullFlavor.NF_SET_16.getValues());
    Map<String, List<String>> vaccinationSite = Map.of(VACCINATION_SITE__PATIENT__PATIENTS_VACCINE_HISTORY.getLocalizedLabel(), NullFlavor.NF_SET_17.getValues());

    List<Map<String, List<String>>> patientVaccineDetails = List.of(productName, vaccinationDate, vaccinationSite);

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        IPatientFullViewEdit iPatientFullViewEdit = UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient();
     //   PatientDetails.forEach(l -> l.forEach((k, v) -> iPatientFullViewEdit.verifyAndSelectNFValues(k, v, v.get(0))));
        iPatientFullViewEdit.clickSaveButton();
        IPatientFullView iPatientFullView = UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(CLICK_TO_VIEW);
    //    PatientDetails.forEach(l -> l.forEach((k, v) -> iPatientFullView.verifyValueForNFField(k, v.get(0))));

        IPatientVaccineHistoryFullViewEdit iPatientVaccineHistoryFullViewEdit = iPatientFullView.clickNewPatientVaccineHistory();
        patientVaccineDetails.forEach(l -> l.forEach((k, v) -> iPatientVaccineHistoryFullViewEdit.verifyAndSelectNFValues(k, v, v.get(0))));
        iPatientVaccineHistoryFullViewEdit.clickSave();

       IPatientVaccineHistoryFullView iPatientVaccineHistoryFullView = UnifiedPageFactory.getPatientFullViewPage()
                .clickOnPatientVaccineHistoryOnGrid(CLICK_TO_VIEW);
        patientVaccineDetails.forEach(l -> l.forEach((k, v) -> iPatientVaccineHistoryFullView.verifyValueForNFField(k, v.get(0))));


    }
}
