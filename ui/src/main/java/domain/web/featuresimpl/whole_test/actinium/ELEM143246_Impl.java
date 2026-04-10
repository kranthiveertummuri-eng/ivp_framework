package domain.web.featuresimpl.whole_test.actinium;

import data.picklists.NF_5_JP;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM143246_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .verifyReporterInstitutionOrganizationBrowserIcon()
                .clickOrganizationNFToggleButton("on")
                .verifyReporterInstitutionOrganizationBrowserIconIsNotDisplayed()
                .verifyOrganizationNFValue()
                .selectOrganizationNFValue(NF_5_JP.VALUE_3.getText()).clickSave();
        UnifiedPageFactory.getReporterFullViewEdit()
                .clickOnEditButtonReporterGrid()
                .verifyReporterInstitutionOrganizationBrowserIconIsNotDisplayed()
                .clickOrganizationNFToggleButton("off")
                .verifyReporterInstitutionOrganizationBrowserIcon();

    }

}
