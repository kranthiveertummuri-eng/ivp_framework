package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;
import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAddReporterTranslationFeature extends IntakeRecordBaseFeature implements Feature {

    private final ReportersComponentModel[] reportersComponentModels;
    private IIntakeItemRecordPage page;
    private IReporterOverlay reporterOverlay;
    private boolean isTranslationPresent;

    public VerifyAddReporterTranslationFeature(boolean isTranslationPresent, ReportersComponentModel... reportersComponentModels) {
        this.isTranslationPresent=isTranslationPresent;
        this.reportersComponentModels = reportersComponentModels;
    }

    @Override
    public void init() {
         page= CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
            Stream.of(reportersComponentModels).forEach(reportersComponentModel -> {
                reporterOverlay = page.getReporterComponent().openReporterOverlay().verifyPopupDisplayed();
                if(isTranslationPresent) {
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
                            .verifyOtherContactOnTranslation(true)
                            .clickOnTranslationOn()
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
                }
                else{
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
        waitForHTML();
        reporterOverlay = page.getReporterComponent().clickReporterLink();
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
                .verifyOtherContactOnTranslation(false);
    }
}