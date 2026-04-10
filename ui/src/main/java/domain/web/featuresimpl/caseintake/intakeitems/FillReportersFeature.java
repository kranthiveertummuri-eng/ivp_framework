package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;
import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class FillReportersFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final ReportersComponentModel[] reportersComponentModels;
    private IIntakeItemRecordPage page;
    private IReporterOverlay reporterOverlay;

    public FillReportersFeature(InboxComponentModel model, ReportersComponentModel... reportersComponentModels) {
        this.model = model;
        this.reportersComponentModels = reportersComponentModels;
    }

    public FillReportersFeature(ReportersComponentModel... reportersComponentModels) {
        this.reportersComponentModels = reportersComponentModels;
    }

    @Override
    public void init() {
        if(model!=null) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }else {
            page= UnifiedPageFactory.getWrappedIntakeItemRecord();
        }
    }

    @Override
    public void execute() {
        waitForHTML();
        Stream.of(reportersComponentModels).forEach(reportersComponentModel -> {
            reporterOverlay = page.getReporterComponent().openReporterOverlay();
            reporterOverlay.verifyPopupDisplayed();
            if (Objects.nonNull(reportersComponentModel.getPrimaryReporter()))
                reporterOverlay.checkPrimaryReporter(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getCountry()))
                reporterOverlay.fillCountry(reportersComponentModel.getCountry());
            if (Objects.nonNull(reportersComponentModel.getFirstName()))
                reporterOverlay.fillFirstName(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getLastName()))
                reporterOverlay.fillLastName(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getReporterSectionValue()))
                reporterOverlay.setReportSectionValue(reportersComponentModel.getReporterSectionValue());
            if (Objects.nonNull(reportersComponentModel.getPhoneNumberNFValue()))
                reporterOverlay.fillPhoneNumber(reportersComponentModel.getPhoneNumberNFValue());
            if (Objects.nonNull(reportersComponentModel.getMiddleName()))
                reporterOverlay.fillMiddleName(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getTitle()))
                reporterOverlay.fillTitle(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getQualification()))
                reporterOverlay.fillQualification(reportersComponentModel.getQualification());
            if (Objects.nonNull(reportersComponentModel.getQualificationDetail()))
                reporterOverlay.fillQualificationDetail(reportersComponentModel);
            if (Objects.nonNull(reportersComponentModel.getContactCorrespondence())) {
                reporterOverlay.isContactCorrespondenceChosen("--None--");
                reporterOverlay.setContactCorrespondenceValue(reportersComponentModel.getContactCorrespondence());
            }
            reporterOverlay.save();
            waitForHTML();
        });
    }
}