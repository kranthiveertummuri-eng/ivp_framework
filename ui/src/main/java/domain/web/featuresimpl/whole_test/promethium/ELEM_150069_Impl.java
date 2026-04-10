package domain.web.featuresimpl.whole_test.promethium;

import com.codeborne.selenide.Selenide;
import data.enums.caseprocessing.CaseStage;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class ELEM_150069_Impl implements Feature {
    private final String stageComment = "Comment";

    private final int caseErrorWidgetRecordsCount = 1;
    private final CaseComponentModel caseComponentModel;
    private List<String> reportsRecordID;

    public ELEM_150069_Impl(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //preconditions
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNarrativeEditIcon("")
                .clickSave();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWidgetRecordsCount(caseErrorWidgetRecordsCount)
                .verifyWarningIconIsDisplayedUnderCaseErrorsWarningWidget();
        //step 2
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)
                //step 3
                .verifySelectedToStage(REVIEW.getName())
                .verifyAvailableTargetOptions(List.of(CaseStage.REVIEW.getName(), CaseStage.FINALIZATION.getName()))
                //step 4
                .selectToStage(CaseStage.FINALIZATION.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(FINALIZATION.getName());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWidgetRecordsCount(caseErrorWidgetRecordsCount)
                .verifyErrorIconIsDisplayedUnderCaseErrorsWarningWidget();
        //step 5
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());
        APIPageFactory.getAPIUpdate().changeCaseNarrative(caseComponentModel.getCaseId(), stageComment);

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(PERFORM_DATA_VERIFICATION_CHECKS)
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE)
                .selectToStage(CaseStage.SUBMISSION.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(SUBMISSION.getName());
        //step 6
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());

        reportsRecordID = APIPageFactory.getCSRReportQuery()
                .getCaseReportsIdsByCaseId(caseComponentModel.getCaseId(), TestContext.getAppUser());
        APIPageFactory.getRestAPIUpdateQuery().deleteCaseReports(reportsRecordID, TestContext.getAppUser());

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(EVALUATE_CASE_FOR_SUBMISSION)
                .selectLastStepStageCheckbox(SUBMISSION_COMPLETE)
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(CLOSED.getName());
    }
}
