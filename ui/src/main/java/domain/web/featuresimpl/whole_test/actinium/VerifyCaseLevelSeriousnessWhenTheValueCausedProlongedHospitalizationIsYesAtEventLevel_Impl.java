package domain.web.featuresimpl.whole_test.actinium;

import data.enums.caseintake.EventEncodingTerms;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import java.util.List;

import static utils.TimeUtils.waitABit;

public class VerifyCaseLevelSeriousnessWhenTheValueCausedProlongedHospitalizationIsYesAtEventLevel_Impl implements Feature {

    List<String> labels = List.of(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_A_C.CAUSED_PROLONGED_HOSPITALIZATION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel());

    String medicallySignificant = UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_SIGNIFICANT__CASE_OVERVIEW__NA.getLocalizedLabel();

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        labels.forEach(label-> UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseSeriousnessCriteriaCheckboxIsSelected(label));

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(EventEncodingTerms.HEPATIC_NECROSIS)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .clickOnSaveButton();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickEventDeleteIcon(EventEncodingTerms.UPPER_RESPIRATORY_INFECTION)
                .clickContinue();

        JavaScriptFunction.waitForHTML(); waitABit();
        UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseSeriousnessCriteriaCheckboxIsSelected(labels.get(0))
                .verifyCausedProlongedHospitalizationCheckBox(false)
                .verifyCaseSeriousnessCriteriaCheckboxIsSelected(medicallySignificant);

    }
}
