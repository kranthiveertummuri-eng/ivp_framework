package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IEventFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.EventComponentModel;
import utils.TestContext;
import utils.LocalizationUtils;

import java.util.List;
import java.util.Objects;

public class VerifyEventAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final List<EventComponentModel> eventComponentModels;

    public VerifyEventAllFieldsFeature(List<EventComponentModel> eventComponentModels) {
        this.eventComponentModels = eventComponentModels;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        eventComponentModels.forEach(model -> {
            String eventAsReported = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE
                    ? model.getEventAsReportedJa()
                    : model.getEventAsReported();

            IEventFullView iEventFullView =UnifiedPageFactory.getEventFullView();

            UnifiedPageFactory.getCaseDetailsPage().clickOnEventInGrid(eventAsReported);
            iEventFullView.verifyEventasReported(eventAsReported);

            if (Objects.nonNull(model.getDiagnosis()))
                iEventFullView.verifyDiagnosisSymptomValue(model.getDiagnosis());

            if (Objects.nonNull(model.getStartDate()))
                iEventFullView.verifyStartDate(model.getStartDate());

            if (Objects.nonNull(model.getEndDate()))
                iEventFullView.verifyEndDate(model.getEndDate());

            if (Objects.nonNull(model.getIsTermHighlighted()))
                iEventFullView.verifyTermHighlightedByReporterValue(model.getIsTermHighlighted());

            if (Objects.nonNull(model.getDuration()))
                iEventFullView.verifyDurationValue(model.getDuration().toString());

            if (Objects.nonNull(model.getDurationUnit()))
                iEventFullView.verifyDurationUnitValue(model.getDurationUnit());

            if (Objects.nonNull(model.getEventSeriousness()))
                iEventFullView.verifySeriousness(model.getEventSeriousness());

            if (Objects.nonNull(model.getOutcome()))
                iEventFullView.verifyOutcomeValue(model.getOutcome().getLabelLocalized());

            if(Objects.nonNull(model.getEventAsReportedInNativeLanguage()))
                iEventFullView.verifyEventAsReportedLocalLanguage(model.getEventAsReportedInNativeLanguage());

            if(Objects.nonNull(model.getNativeLanguage()))
                iEventFullView.verifyEventLocalLanguage(LocalizationUtils.translate(model.getNativeLanguage()));

            if(Objects.nonNull(model.getMeddraCodeValue()))
                iEventFullView.verifyEventMedDRALLT(LocalizationUtils.translate(model.getMeddraCodeValue()));

            if(Objects.nonNull(model.getAlwaysSerious()))
                iEventFullView.verifyAlwaysSeriousCheckboxState(model.getAlwaysSerious());

            if(Objects.nonNull(model.getMedicallySignificantBoolean()))
                iEventFullView.verifyMedicallySignificantCheckboxState(model.getMedicallySignificantBoolean());

            if(Objects.nonNull(model.getAesiEvent()))
                iEventFullView.verifyAESIEventCheckboxState(model.getAesiEvent());

            if(Objects.nonNull(model.getIarAndIrr()))
                iEventFullView.verifyIarIrrEventCheckboxState(model.getIarAndIrr());

            if (Objects.nonNull(model.getDateEventBecameSerious()))
                iEventFullView.verifyDateEventBecameSerious(model.getDateEventBecameSerious());

            if (Objects.nonNull(model.getDmeOverrideJustification()))
                iEventFullView.verifyDMEOverrideJustification(model.getDmeOverrideJustification());

            if (Objects.nonNull(model.getAesiEventOverrideJustification()))
                iEventFullView.verifyAESIEventOverrideJustificationFieldValue(model.getAesiEventOverrideJustification());

            iEventFullView.closeRecordTab();
        });
    }
}
