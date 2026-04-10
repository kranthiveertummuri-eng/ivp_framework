package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import utils.LocalizationUtils;

import java.util.Objects;

public class VerifyReporterAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private InboxComponentModel model;
    private final ReportersComponentModel reportersComponentModel;
    private IIntakeItemRecordPage page = UnifiedPageFactory.getWrappedIntakeItemRecord();

    public VerifyReporterAllFieldsFeature(InboxComponentModel model, ReportersComponentModel reportersComponentModel) {
        this.model = model;
        this.reportersComponentModel = reportersComponentModel;
    }

    public VerifyReporterAllFieldsFeature(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        final IReporterOverlay reporterOverlay = page.getReporterComponent().clickReporterLink();
        if (Objects.nonNull(reportersComponentModel.getTitle()))
            reporterOverlay.verifyTitleSalutation(reportersComponentModel.getTitle());
        if (Objects.nonNull(reportersComponentModel.getCountry()))
            reporterOverlay.verifyCountry(reportersComponentModel.getCountry().getLabelLocalized());
        if (Objects.nonNull(reportersComponentModel.getCountryNFValue()))
            reporterOverlay.verifyCountry(reportersComponentModel.getCountryNFValue());
        if (Objects.nonNull(reportersComponentModel.getCounty()))
            reporterOverlay.verifyCounty(reportersComponentModel.getCounty());
        if (Objects.nonNull(reportersComponentModel.getStateOrProvince1()))
            reporterOverlay.verifyStateOrProvince1(reportersComponentModel.getStateOrProvince1());
        if (Objects.nonNull(reportersComponentModel.getStateOrProvince2()))
            reporterOverlay.verifyStateOrProvince2(reportersComponentModel.getStateOrProvince2());
        if (Objects.nonNull(reportersComponentModel.getFirstName()))
            reporterOverlay.verifyFirstName(reportersComponentModel.getFirstName());
        if (Objects.nonNull(reportersComponentModel.getMiddleName()))
            reporterOverlay.verifyMiddleName(reportersComponentModel.getMiddleName());
        if (Objects.nonNull(reportersComponentModel.getLastName()))
            reporterOverlay.verifyLastName(reportersComponentModel.getLastName());
        if (Objects.nonNull(reportersComponentModel.getCity()))
            reporterOverlay.verifyCity(reportersComponentModel.getCity());
        if (Objects.nonNull(reportersComponentModel.getStreet()))
            reporterOverlay.verifyStreet(reportersComponentModel.getStreet());
        if (Objects.nonNull(reportersComponentModel.getStreetAddress2()))
            reporterOverlay.verifyStreetAddress2(reportersComponentModel.getStreetAddress2());
        if (Objects.nonNull(reportersComponentModel.getPostalCode()))
            reporterOverlay.verifyPostalCode(reportersComponentModel.getPostalCode());
        if (Objects.nonNull(reportersComponentModel.getQualification()))
            reporterOverlay.verifyQualification(LocalizationUtils.translate(reportersComponentModel.getQualification()));
        if (Objects.nonNull(reportersComponentModel.getDepartment()))
            reporterOverlay.verifyDepartment(reportersComponentModel.getDepartment());
        if (Objects.nonNull(reportersComponentModel.getOrganisation()))
            reporterOverlay.verifyOrganization(reportersComponentModel.getOrganisation());
        if (Objects.nonNull(reportersComponentModel.getPhoneNumber()))
            reporterOverlay.verifyPhoneNumber(reportersComponentModel.getPhoneNumber());
        if(Objects.nonNull(reportersComponentModel.getPrimaryReporter()))
            reporterOverlay.verifyPrimaryReporterState(reportersComponentModel.getPrimaryReporter());
        if(Objects.nonNull(reportersComponentModel.getFaxNumber()))
            reporterOverlay.verifyFaxNumber(reportersComponentModel.getFaxNumber());
        if(Objects.nonNull(reportersComponentModel.getEmail()))
            reporterOverlay.verifyEmailAddress(reportersComponentModel.getEmail());
    }
}
