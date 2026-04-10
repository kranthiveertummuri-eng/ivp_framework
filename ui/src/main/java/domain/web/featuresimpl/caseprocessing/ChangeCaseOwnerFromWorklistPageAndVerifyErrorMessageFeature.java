package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ChangeCaseOwnerFromWorklistPageAndVerifyErrorMessageFeature implements Feature {
    private final CaseComponentModel caseComponentModel;
    private final AppUser newOwner;

    public ChangeCaseOwnerFromWorklistPageAndVerifyErrorMessageFeature(CaseComponentModel caseComponentModel, AppUser newOwner) {
        this.caseComponentModel = caseComponentModel;
        this.newOwner = newOwner;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseItemsPage()
                .clickAdditionalActionsInRowByCaseNumber(caseComponentModel.getCaseNumber())
                .clickChangeOwnerUnderDropDown()
                .selectOwner(newOwner.getName())
                .save();
        CaseIntakePageFactory.getWrappedChangeOwnerOverlay()
                .verifyWarningMessageCp(UIStrings.OWNERSHIP_ASSIGNMENT_IS_LIMITED_TO_THE_USERS_WITHIN_THE_SAME_BUSINESS_UNIT)
                .clickCancelButton();

    }
}
