package domain.web.pageobjects.components.caseintake.itemcomponents;

import data.enums.caseprocessing.CaseStage;
import data.enums.caseprocessing.TaskEnum;
import domain.web.pageobjects.overlays.caseintake.IRoutingCommentOverlay;

import java.util.List;

public interface IActivityPublisherComponent {

    IActivityPublisherComponent selectCheckbox(TaskEnum value);
    IActivityPublisherComponent selectCheckbox(TaskEnum value, String comment);

    IRoutingCommentOverlay selectLastStepStageCheckbox(TaskEnum checkboxName);

    IActivityPublisherComponent verifyCompletedStage(CaseStage stage);

    IActivityPublisherComponent verifyCurrentCaseStage(String stage);

    IActivityPublisherComponent verifyCaseStagePath(List<String> stages);

    IActivityPublisherComponent verifyIfTaskIsPresentInUpcomingAndOverdueTasks(String taskName, boolean shouldBePresent);

    IActivityPublisherComponent verifyIfTaskIsPresentInCompletedTasks(String taskName, boolean shouldBePresent);

    IActivityPublisherComponent verifyTaskDescriptionContainsText(String taskName, String text);

    IActivityPublisherComponent verifyCurrentCaseOwner(String owner);

    IActivityPublisherComponent clickRefresh();
}
