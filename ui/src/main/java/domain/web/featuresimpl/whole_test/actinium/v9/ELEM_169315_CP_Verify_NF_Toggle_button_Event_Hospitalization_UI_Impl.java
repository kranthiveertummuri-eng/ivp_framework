package domain.web.featuresimpl.whole_test.actinium.v9;

import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.constans.UIStrings.CLICK_TO_VIEW;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.CITY__EVENT__HOSPITALIZATION;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__EVENT__HOSPITALIZATION;

public class ELEM_169315_CP_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl implements Feature {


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

        city = CITY__EVENT__HOSPITALIZATION.getLocalizedLabel();
        cityNFValues = List.of(NF.NI.getText());
        cityNFValue = NF.NI.getText();

        stateProvince = STATE_OR_PROVINCE__EVENT__HOSPITALIZATION.getLocalizedLabel();
        stateProvinceNFValues = List.of(NF.NI.getText());
        stateProvinceNFValue = NF.NI.getText();

        hospitalizationDuration =HOSPITALIZATION_DURATION__EVENT__HOSPITALIZATION.getLocalizedLabel();
        hospitalizationDurationNFValues = List.of(NF.NI.getText());
        hospitalizationDurationNFValue = NF.NI.getText();

        hospitalName = HOSPITAL_NAME__EVENT__HOSPITALIZATION.getLocalizedLabel();
        hospitalNameNFValues = List.of(NF.NI.getText());
        hospitalNameNFValue = NF.NI.getText();

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .clickCausedProlongedHospitalizationCB()
                .clickOnSaveButton()
                .clickOnEventInGrid(CLICK_TO_VIEW)
                .clickNewEventHospitalization()
                .verifyAndSelectNFValues(city,cityNFValues,cityNFValue)
                .verifyAndSelectNFValues(stateProvince,stateProvinceNFValues,stateProvinceNFValue)
                .verifyAndSelectNFValues(hospitalizationDuration,hospitalizationDurationNFValues,hospitalizationDurationNFValue)
                .verifyAndSelectHospitalNameNFValues(hospitalName,hospitalNameNFValues,hospitalNameNFValue)
                .save()
                .clickOnEventHospitalizationInGrid(hospitalNameNFValue)
                .verifyCityNFValue(cityNFValue)
                .verifyStateProvinceNFValue(stateProvinceNFValue)
                .verifyHospitalizationDurationNFValue(hospitalizationDurationNFValue)
                .verifyHospitalNameNFValue(hospitalNameNFValue);
    }
}
