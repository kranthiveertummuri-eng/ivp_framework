package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;

public class EditReporterSectionFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final ReportersComponentModel reportersComponentModel;
    private IIntakeItemRecordPage page;
    private IReporterOverlay editReporter;

    public EditReporterSectionFeature(InboxComponentModel model, ReportersComponentModel reportersComponentModel) {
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
        if (Objects.nonNull(reportersComponentModel.getCountryNFValue()))
            editReporter.setCountryNFValue(reportersComponentModel.getCountryNFValue());
        if (Objects.nonNull(reportersComponentModel.getQualificationNFValue()))
            editReporter.setQualificationNoneValue(reportersComponentModel.getQualificationNFValue());
        if (Objects.nonNull(reportersComponentModel.getPhoneNumberNFValue()))
            editReporter.setPhoneNumberNoneValue(reportersComponentModel.getPhoneNumberNFValue());
        if (Objects.nonNull(reportersComponentModel.getPrimaryReporter()))
            editReporter.checkPrimaryReporter(reportersComponentModel);
        if (Objects.nonNull(reportersComponentModel.getCountry()))
            editReporter.fillCountry(reportersComponentModel.getCountry());
        if (Objects.nonNull(reportersComponentModel.getQualification()))
            editReporter.fillQualification(reportersComponentModel.getQualification());
        if (Objects.nonNull(reportersComponentModel.getFirstName()))
            editReporter.fillFirstName(reportersComponentModel);
        if (Objects.nonNull(reportersComponentModel.getLastName()))
            editReporter.fillLastName(reportersComponentModel);
        if (Objects.nonNull(reportersComponentModel.getReporterSectionValue()))
            editReporter.setReportSectionValue(reportersComponentModel.getReporterSectionValue());
        if (Objects.nonNull(reportersComponentModel.getReporterSectionValue()))
            editReporter.setReportSectionValue(reportersComponentModel.getReporterSectionValue());
        if (Objects.nonNull(reportersComponentModel.getReporterSourceOther()))
            editReporter.fillReporterSourceOther(reportersComponentModel.getReporterSourceOther());
        if (Objects.nonNull(reportersComponentModel.getContactCorrespondence()))
            editReporter.setContactCorrespondenceValue(reportersComponentModel.getContactCorrespondence());
        if (Objects.nonNull(reportersComponentModel.getMiddleName()))
            editReporter.fillMiddleName(reportersComponentModel);
        if (Objects.nonNull(reportersComponentModel.getTitle()))
            editReporter.fillTitle(reportersComponentModel);
        if (Objects.nonNull(reportersComponentModel.getQualification()))
            editReporter.fillQualification(reportersComponentModel.getQualification());
        if (Objects.nonNull(reportersComponentModel.getQualificationDetail()))
            editReporter.fillQualificationDetail(reportersComponentModel);
        editReporter.verifyPopupDisplayed().save();
    }
}