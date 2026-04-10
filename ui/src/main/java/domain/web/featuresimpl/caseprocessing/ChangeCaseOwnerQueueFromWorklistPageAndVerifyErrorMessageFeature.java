package domain.web.featuresimpl.caseprocessing;

import data.constans.UIErrors;
import data.constans.UIStrings;
import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

public class ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature implements Feature {
    private String recordNumber;
    private String newOwner;
    private String ownerType;
    public ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature(String recordNumber, String newOwner,  String ownerType) {
        this.recordNumber = recordNumber;
        this.newOwner = newOwner;
        this.ownerType = ownerType;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseItemsPage()
                .clickAdditionalActionsInRowByCaseNumber(recordNumber)
                .clickChangeOwnerUnderDropDown()
                .selectOwnerType(ownerType)
                .selectOwner(newOwner)
                .save();
        CaseIntakePageFactory.getWrappedChangeOwnerOverlay()
                .verifyDVRErrorMessage(UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_PERMISSIONS)
                .clickCancelButton();

    }
}
