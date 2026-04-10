package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;

import java.util.Objects;
import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class FillEventsComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final EventComponentModel[] eventComponentModels;
    private ICaseEventOverlay event;

    public FillEventsComponentFeature(InboxComponentModel model, EventComponentModel... eventComponentModels) {
        this.model = model;
        this.eventComponentModels = eventComponentModels;
    }

    public FillEventsComponentFeature(EventComponentModel... eventComponentModels) {
        this.eventComponentModels = eventComponentModels;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        Stream.of(eventComponentModels).forEach(eventComponentModel -> {
            event = UnifiedPageFactory.getWrappedIntakeItemRecord()
                    .getCaseEventComponent()
                    .openCaseEventOverlay();
            if (Objects.nonNull(eventComponentModel.getStartDate()))
                event.fillStartDate(eventComponentModel.getStartDate());
            if (Objects.nonNull(eventComponentModel.getEndDate()))
                event.fillEndDate(eventComponentModel.getEndDate());
            if (Objects.nonNull(eventComponentModel.getEventAsReported()))
                event.fillEventAsReported(eventComponentModel.getEventAsReported());
            if (Objects.nonNull(eventComponentModel.getOutcome()))
                event.fillOutcome(eventComponentModel.getOutcome().getLabelLocalized());
            if (Objects.nonNull(eventComponentModel.getCausedProlongedHospitalization()))
                event.clickCheckbox(CaseEventOverlay.CaseEventOverlayFields.CAUSED_PROLONGED);
            if (Objects.nonNull(eventComponentModel.getMedicallySignificant()))
                event.clickCheckbox(CaseEventOverlay.CaseEventOverlayFields.MEDICALLY_SIGNIFICANT);
            if (Objects.nonNull(eventComponentModel.getDiagnosis()))
                event.selectDiagnosis(eventComponentModel.getDiagnosis());
            event.save();
            waitForHTML();
            event.waitUntilModalWindowDisappeared();
        });
    }
}