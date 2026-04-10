package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;

public class VerifyReporterSectionFieldsAndDVCFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final ReportersComponentModel reportersComponentModel;
    private IIntakeItemRecordPage page;
    private IReporterOverlay reporterOverlay;

    public VerifyReporterSectionFieldsAndDVCFeature(InboxComponentModel model, ReportersComponentModel reportersComponentModel) {
        this.model = model;
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        reporterOverlay = page.getReporterComponent().clickReporterLink();
        if (Objects.nonNull(reportersComponentModel.getCountry()))
            reporterOverlay.verifyCountry(reportersComponentModel.getCountry().getLabelLocalized());
        if (Objects.nonNull(reportersComponentModel.getStateOrProvince1()))
            reporterOverlay.verifyStateOrProvince1(reportersComponentModel.getStateOrProvince1());
        if (Objects.nonNull(reportersComponentModel.getStateOrProvince2()))
            reporterOverlay.verifyStateOrProvince2(reportersComponentModel.getStateOrProvince2());
        reporterOverlay.verifyCountryWarningMessage("Country");
    }
}