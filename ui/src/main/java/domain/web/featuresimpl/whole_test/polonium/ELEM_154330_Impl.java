package domain.web.featuresimpl.whole_test.polonium;

import data.enums.AppUser;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;

public class ELEM_154330_Impl implements Feature {

    private final String intakeName;
    private final String mrdJustificationOtherDescription = "Random Description";
    private final AppUser user;

    public ELEM_154330_Impl(String intakeName, AppUser user) {
        this.intakeName = intakeName;
        this.user = user;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .waitUntilLoaded()
                .clickEditButton()
                .waitUntilLoaded()
                .setMrdAsToday()
                .selectMrdJustification(Justification.UPDATING_TO_DATE_WHEN_RECORD_WAS_RECEIVED_BY_COMPANY_REPRESENTATIVE.getValue())
                .verifyIfMrdJustificationOtherIsEnabled(false)
                .selectMrdJustification(Justification.OTHER.getValue())
                .verifyIfMrdJustificationOtherIsEnabled(true)
                .setMrdJustificationDescription(mrdJustificationOtherDescription)
                .clickOnSaveButtonFullView();

        APIPageFactory.getAPIVerify().verifyIntakeMrdJustificationOther(intakeName, user, mrdJustificationOtherDescription);
    }
}
