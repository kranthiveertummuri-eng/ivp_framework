package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEditReporterTranslationFeature extends IntakeRecordBaseFeature implements Feature {

    private final ReportersComponentModel reportersComponentModel;
    private IIntakeItemRecordPage page;
    private IReporterOverlay reporterOverlay;
    private final ReportersComponentModel reportersComponentModelTranslation;
    private boolean isTranslationPresent;

    public VerifyEditReporterTranslationFeature(boolean isTranslationPresent, ReportersComponentModel reportersComponentModel, ReportersComponentModel reportersComponentModelTranslation) {
        this.isTranslationPresent = isTranslationPresent;
        this.reportersComponentModel = reportersComponentModel;
        this.reportersComponentModelTranslation = reportersComponentModelTranslation;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
        reporterOverlay = page.getReporterComponent().edit();
        if (isTranslationPresent) {
            reporterOverlay.verifyTranslationOffDisplayed(true)
                    .clickOnTranslationOff()
                    .verifyTranslationOnDisplayed(true)
                    .verifyDepartmentOnTranslation(true)
                    .verifyFirstNameOnTranslation(true)
                    .verifyMiddleNameOnTranslation(true)
                    .verifyLastNameOnTranslation(true)
                    .verifyOrganizationOnTranslation(true)
                    .verifyStreetAddressOnTranslation(true)
                    .verifyStreetAddress2OnTranslation(true)
                    .verifyCityOnTranslation(true)
                    .verifyCountryOnTranslation(true)
                    .verifyOtherContactOnTranslation(true);
            reporterOverlay.clickOnTranslationOn()
                    .verifyTranslationOffDisplayed(true)
                    .verifyDepartmentOnTranslation(false)
                    .verifyFirstNameOnTranslation(false)
                    .verifyMiddleNameOnTranslation(false)
                    .verifyLastNameOnTranslation(false)
                    .verifyOrganizationOnTranslation(false)
                    .verifyStreetAddressOnTranslation(false)
                    .verifyStreetAddress2OnTranslation(false)
                    .verifyCityOnTranslation(false)
                    .verifyCountryOnTranslation(false)
                    .verifyOtherContactOnTranslation(false)
                    .clickOnTranslationOff()
                    .verifyTranslationOnDisplayed(true);
            fillTranslationValues();
            reporterOverlay.verifyTranslationOnDisplayed(true)
                    .verifyDepartmentOnTranslation(true)
                    .verifyFirstNameOnTranslation(true)
                    .verifyMiddleNameOnTranslation(true)
                    .verifyLastNameOnTranslation(true)
                    .verifyOrganizationOnTranslation(true)
                    .verifyStreetAddressOnTranslation(true)
                    .verifyStreetAddress2OnTranslation(true)
                    .verifyCityOnTranslation(true)
                    .verifyCountryOnTranslation(true)
                    .verifyOtherContactOnTranslation(true);
            verifyTranslationValues();
            reporterOverlay.clickOnTranslationOn()
                    .verifyTranslationOffDisplayed(true)
                    .verifyDepartmentOnTranslation(false)
                    .verifyFirstNameOnTranslation(false)
                    .verifyMiddleNameOnTranslation(false)
                    .verifyLastNameOnTranslation(false)
                    .verifyOrganizationOnTranslation(false)
                    .verifyStreetAddressOnTranslation(false)
                    .verifyStreetAddress2OnTranslation(false)
                    .verifyCityOnTranslation(false)
                    .verifyCountryOnTranslation(false)
                    .verifyOtherContactOnTranslation(false);
            verifyJapanValues();
        } else {
            reporterOverlay.verifyTranslationOffDisplayed(false)
                    .verifyTranslationOnDisplayed(false)
                    .verifyDepartmentOnTranslation(false)
                    .verifyFirstNameOnTranslation(false)
                    .verifyMiddleNameOnTranslation(false)
                    .verifyLastNameOnTranslation(false)
                    .verifyOrganizationOnTranslation(false)
                    .verifyStreetAddressOnTranslation(false)
                    .verifyStreetAddress2OnTranslation(false)
                    .verifyCityOnTranslation(false)
                    .verifyCountryOnTranslation(false)
                    .verifyOtherContactOnTranslation(false);
        }
    }

    private void verifyJapanValues() {
        if (Objects.nonNull(reportersComponentModel.getCountry()))
            reporterOverlay.verifyCountry(reportersComponentModel.getCountry().getLabelLocalized());
        if (Objects.nonNull(reportersComponentModel.getStateOrProvince1()))
            reporterOverlay.verifyStateOrProvince1(reportersComponentModel.getStateOrProvince1());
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
        if (Objects.nonNull(reportersComponentModel.getPostalCode()))
            reporterOverlay.verifyPostalCode(reportersComponentModel.getPostalCode());
        if (Objects.nonNull(reportersComponentModel.getQualification()))
            reporterOverlay.verifyQualification(reportersComponentModel.getQualification());
        if (Objects.nonNull(reportersComponentModel.getDepartment()))
            reporterOverlay.verifyDepartment(reportersComponentModel.getDepartment());
    }

    private void verifyTranslationValues() {
        if (Objects.nonNull(reportersComponentModelTranslation.getFirstName()))
            reporterOverlay.verifyFirstNameTranslationValue(reportersComponentModelTranslation.getFirstName());
        if (Objects.nonNull(reportersComponentModelTranslation.getMiddleName()))
            reporterOverlay.verifyMiddleNameTranslationValue(reportersComponentModelTranslation.getMiddleName());
        if (Objects.nonNull(reportersComponentModelTranslation.getLastName()))
            reporterOverlay.verifyLastNameTranslationValue(reportersComponentModelTranslation.getLastName());
        if (Objects.nonNull(reportersComponentModelTranslation.getDepartment()))
            reporterOverlay.verifyDepartmentTranslationValue(reportersComponentModelTranslation.getDepartment());
        if (Objects.nonNull(reportersComponentModelTranslation.getOrganisation()))
            reporterOverlay.verifyOrganizationTranslationValue(reportersComponentModelTranslation.getOrganisation());
    }

    private void fillTranslationValues() {
        if (Objects.nonNull(reportersComponentModelTranslation.getFirstName()))
            reporterOverlay.fillFirstNameTranslation(reportersComponentModelTranslation);
        if (Objects.nonNull(reportersComponentModelTranslation.getLastName()))
            reporterOverlay.fillLastNameTranslation(reportersComponentModelTranslation);
        if (Objects.nonNull(reportersComponentModelTranslation.getMiddleName()))
            reporterOverlay.fillMiddleNameTranslation(reportersComponentModelTranslation);
        if (Objects.nonNull(reportersComponentModelTranslation.getDepartment()))
            reporterOverlay.fillDepartmentTranslation(reportersComponentModelTranslation);
        if (Objects.nonNull(reportersComponentModelTranslation.getOrganisation()))
            reporterOverlay.fillOrganizationTranslation(reportersComponentModelTranslation);
        reporterOverlay.saveOnEditPage();
    }
}