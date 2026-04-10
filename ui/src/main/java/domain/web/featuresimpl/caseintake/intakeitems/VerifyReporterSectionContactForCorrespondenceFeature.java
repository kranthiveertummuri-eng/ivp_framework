package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;

public class VerifyReporterSectionContactForCorrespondenceFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final ReportersComponentModel reportersComponentModel;
    private IIntakeItemRecordPage page;
    private IReporterOverlay editReporter;

    public VerifyReporterSectionContactForCorrespondenceFeature(InboxComponentModel model, ReportersComponentModel reportersComponentModel) {
        this.model = model;
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        editReporter = page.getReporterComponent().editRow().verifyPopupDisplayed();
        if (Objects.nonNull(reportersComponentModel.getContactCorrespondence()))
            editReporter.isContactCorrespondenceChosen(reportersComponentModel.getContactCorrespondence());
        editReporter.cancel();
    }
}