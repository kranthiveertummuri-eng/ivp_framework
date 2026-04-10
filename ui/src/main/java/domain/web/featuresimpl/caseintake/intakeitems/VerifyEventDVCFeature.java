package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEventDVCFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final EventComponentModel eventModel;
    private IIntakeItemRecordPage page;
    private boolean isDisplayed;

    public VerifyEventDVCFeature(InboxComponentModel model, EventComponentModel eventModel, boolean isDisplayed) {
        this.model = model;
        this.eventModel = eventModel;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        ICaseEventOverlay eventOverlay =
                page.getCaseEventComponent().editRecord();
        waitForHTML();
        //all tests that require below verification disabled, verification need to be updated if test still valid
        if (Objects.nonNull(eventModel.getCausedProlongedHospitalization()))
            eventOverlay.verifyWarningMessage("Caused / Prolonged Hospitalization", eventModel.getCausedProlongedHospitalization().toString(), isDisplayed);
        if (Objects.nonNull(eventModel.getDiagnosis()))
            eventOverlay.verifyWarningMessage("Diagnosis / Symptom", eventModel.getDiagnosis(), isDisplayed);
        if (Objects.nonNull(eventModel.getStartDate()))
            eventOverlay.verifyWarningMessage("Start Date", eventModel.getStartDate(), isDisplayed);
        eventOverlay.cancel();
    }
}
