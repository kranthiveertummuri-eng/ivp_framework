package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.HospitalizationComponentModel;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class FillEventHospitalizationsStartEndDatesFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final HospitalizationComponentModel hospitalizationModel;
    private IIntakeItemRecordPage page;

    public FillEventHospitalizationsStartEndDatesFeature(InboxComponentModel model, HospitalizationComponentModel hospitalizationModel) {
        this.model = model;
        this.hospitalizationModel = hospitalizationModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IEventHospitalizationsOverlay eventHospitalizationOverlay = page.getEventHospitalizationComponent().clickNewButton();

        eventHospitalizationOverlay.fillStartDate(hospitalizationModel.getStartDate());
        eventHospitalizationOverlay.fillStartDate(hospitalizationModel.getStartDate());


        eventHospitalizationOverlay.save();
    }
}
