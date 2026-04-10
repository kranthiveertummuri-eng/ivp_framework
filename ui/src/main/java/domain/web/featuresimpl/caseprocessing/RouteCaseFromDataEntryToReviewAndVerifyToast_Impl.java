package domain.web.featuresimpl.caseprocessing;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.RandomUtil;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.*;

public class RouteCaseFromDataEntryToReviewAndVerifyToast_Impl implements Feature {

    private final String caseNumber;
    private final String nextBUName;

    public RouteCaseFromDataEntryToReviewAndVerifyToast_Impl(String caseNumber, String nextBUName){
        this.caseNumber = caseNumber;
        this.nextBUName = nextBUName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String toastMessage = "The Case " +caseNumber +" moves to the Review stage and is assigned to "
                + nextBUName +".";

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)
                .selectToStage(REVIEW.getName())
                .verifySelectedToStage(REVIEW.getName())
                .typeComment(RandomUtil.getRandomString())
                .save()
                .verifyToastMessageAfterRouting(toastMessage);
    }
}
