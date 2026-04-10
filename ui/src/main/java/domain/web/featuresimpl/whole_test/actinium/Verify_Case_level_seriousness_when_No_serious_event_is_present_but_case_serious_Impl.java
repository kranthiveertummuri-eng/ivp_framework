package domain.web.featuresimpl.whole_test.actinium;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.EventEncodingTerms;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import java.util.List;

import static utils.TimeUtils.waitABit;

public class Verify_Case_level_seriousness_when_No_serious_event_is_present_but_case_serious_Impl implements Feature {

    List<String> labels = List.of(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_A_C.CAUSED_PROLONGED_HOSPITALIZATION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel());

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(EventEncodingTerms.RASH)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .clickCausedProlongedHospitalizationCB()
                .clickOnSaveButton();

        Selenide.refresh();
        JavaScriptFunction.waitForHTML(); waitABit();
        labels.forEach(label -> UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseSeriousnessCriteriaCheckboxIsSelected(label));

        UnifiedPageFactory.getCaseOverviewFullView()
                .clickOnEditButtonFullView();

        UnifiedPageFactory.getCaseOverviewFullViewEdit()
                .clickOverrideCSCB()
                .unCheckLifeThreateningCB()
                .clickOnSaveButtonFullView();

        UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseSeriousCheckBox(true)
                .verifyLifeThreateningCheckBox(false)
                .verifyCausedProlongedHospitalizationCheckBox(true);

    }
}
