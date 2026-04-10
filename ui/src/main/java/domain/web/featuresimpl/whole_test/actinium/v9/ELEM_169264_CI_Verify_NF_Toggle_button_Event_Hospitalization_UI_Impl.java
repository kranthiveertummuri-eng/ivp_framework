package domain.web.featuresimpl.whole_test.actinium.v9;

import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

import java.util.List;

import static data.constans.UIStrings.*;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.CITY__EVENT__HOSPITALIZATION;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public class ELEM_169264_CI_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl implements Feature {


    private String city;
    private List<String> cityNFValues;
    private String cityNFValue;

    private String stateProvince;
    private List<String> stateProvinceNFValues;
    private String stateProvinceNFValue;

    private String hospitalizationDuration;
    private List<String> hospitalizationDurationNFValues;
    private String hospitalizationDurationNFValue;

    private String hospitalName;
    private List<String> hospitalNameNFValues;
    private String hospitalNameNFValue;


    @Override
    public void init() {

        city = LocalizationUtils.translate(CITY__EVENT__HOSPITALIZATION.getLocalizedLabel());
        cityNFValues = List.of(LocalizationUtils.translate(NF.NI.getText()));
        cityNFValue = LocalizationUtils.translate(NF.NI.getText());

        stateProvince = LocalizationUtils.translate(STATE_OR_PROVINCE__EVENT__HOSPITALIZATION.getLocalizedLabel());
        stateProvinceNFValues = List.of(LocalizationUtils.translate(NF.NI.getText()));
        stateProvinceNFValue = LocalizationUtils.translate(NF.NI.getText());

        hospitalizationDuration = LocalizationUtils.translate(HOSPITALIZATION_DURATION__EVENT__HOSPITALIZATION.getLocalizedLabel());
        hospitalizationDurationNFValues = List.of(LocalizationUtils.translate(NF.NI.getText()));
        hospitalizationDurationNFValue = LocalizationUtils.translate(NF.NI.getText());

        hospitalName = LocalizationUtils.translate(HOSPITAL_NAME__EVENT__HOSPITALIZATION.getLocalizedLabel());
        hospitalNameNFValues = List.of(LocalizationUtils.translate(NF.NI.getText()));
        hospitalNameNFValue = LocalizationUtils.translate(NF.NI.getText());


    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .clickCausedProlongedHospitalizationCB()
                .clickOnSaveButton()
                .clickOnEventInGrid(LocalizationUtils.translate(CLICK_TO_VIEW));

        UnifiedPageFactory.getEventFullView()
                .clickNewEventHospitalization()
                .verifyAndSelectNFValues(city, cityNFValues, cityNFValue)
                .verifyAndSelectNFValues(stateProvince, stateProvinceNFValues, stateProvinceNFValue)
                .verifyAndSelectNFValues(hospitalizationDuration, hospitalizationDurationNFValues, hospitalizationDurationNFValue)
                .verifyAndSelectHospitalNameNFValues(hospitalName, hospitalNameNFValues, hospitalNameNFValue)
                .save()
                .clickOnEventHospitalizationInGrid(hospitalNameNFValue)
                .verifyCityNFValue(cityNFValue)
                .verifyStateProvinceNFValue(stateProvinceNFValue)
                .verifyHospitalizationDurationNFValue(hospitalizationDurationNFValue)
                .verifyHospitalNameNFValue(hospitalNameNFValue);
    }
}
