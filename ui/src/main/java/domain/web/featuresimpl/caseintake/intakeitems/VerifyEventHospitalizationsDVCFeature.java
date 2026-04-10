package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.HospitalizationComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEventHospitalizationsDVCFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final HospitalizationComponentModel hospitalizationModel;
    private IIntakeItemRecordPage page;
    private boolean closeLastWindow;

    public VerifyEventHospitalizationsDVCFeature(InboxComponentModel model, HospitalizationComponentModel hospitalizationModel, boolean closeLastWindow) {
        this.model = model;
        this.hospitalizationModel = hospitalizationModel;
        this.closeLastWindow = closeLastWindow;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IEventHospitalizationsOverlay eventHospitalizationOverlay =
                page.getEventHospitalizationComponent().editRecord(Row.builder().build());
        if (Objects.nonNull(hospitalizationModel.getHospitalName()))
            eventHospitalizationOverlay.verifyWarningMessage("Hospital Name", hospitalizationModel.getHospitalName());
        if (Objects.nonNull(hospitalizationModel.getStartDate()))
            eventHospitalizationOverlay.verifyWarningMessage("Hospitalization Start Date", hospitalizationModel.getStartDate());
        if (Objects.nonNull(hospitalizationModel.getDuration()))
            eventHospitalizationOverlay.verifyWarningMessage("Hospitalization Duration", hospitalizationModel.getDuration());
        if (Objects.nonNull(hospitalizationModel.getUnit()))
            eventHospitalizationOverlay.verifyWarningMessage("Hospitalization Duration [Unit]", hospitalizationModel.getUnit());
        eventHospitalizationOverlay.cancel();
        if (closeLastWindow)
            page.closeLastWindow();
    }
}
