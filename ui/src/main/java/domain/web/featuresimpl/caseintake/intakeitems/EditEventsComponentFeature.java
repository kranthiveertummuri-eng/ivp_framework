package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;
import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class EditEventsComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final EventComponentModel[] eventComponentModels;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay event;

    public EditEventsComponentFeature(InboxComponentModel model, EventComponentModel... eventComponentModels) {
        this.model = model;
        this.eventComponentModels = eventComponentModels;
    }

    public EditEventsComponentFeature(EventComponentModel... eventComponentModels) {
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
            event = UnifiedPageFactory.getWrappedIntakeItemRecord().getCaseEventComponent().editRecord();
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
            if (Objects.nonNull(eventComponentModel.getAesiEvent()))
                event.setAesiEvent(eventComponentModel.getAesiEvent());
            if (Objects.nonNull(eventComponentModel.getDme()))
                event.setDME(eventComponentModel.getDme());
            if (Objects.nonNull(eventComponentModel.getIarAndIrr()))
                event.setIarAndIrr(eventComponentModel.getIarAndIrr());
            if (Objects.nonNull(eventComponentModel.getAesiEventOverrideJustification()))
                event.setAesiEventOverrideJustification(eventComponentModel.getAesiEventOverrideJustification());
            if (Objects.nonNull(eventComponentModel.getDmeOverrideJustification()))
                event.setDMEOverrideJustification(eventComponentModel.getDmeOverrideJustification());
            event.save();
            waitForHTML();
            event.waitUntilModalWindowDisappeared();
        });
    }
}