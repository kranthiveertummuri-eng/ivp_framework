package domain.web.featuresimpl.technetium.task;

import data.picklists.TaskPriority;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.ITask;
import data.models.caseintake.TaskComponentModel;
import utils.LocalizationUtils;

public class ELEM_299876_VerifyTranslationsForTasksAndMilestones_Impl implements Feature {

    private TaskComponentModel taskModel;


    public ELEM_299876_VerifyTranslationsForTasksAndMilestones_Impl(TaskComponentModel taskModel) {
        this.taskModel = taskModel;
    }

    @Override
    public void init() {
        UnifiedPageFactory.getCaseDetailsPage().openCreatedTask(taskModel.getSubject());
    }


    @Override
    public void execute() {
        ITask task = UnifiedPageFactory.getTaskView();
        task.verifyCreatedByValue("JP Global Intake Supervisor").verifyDescriptionValue(taskModel.getDescription())
                .verifyPriorityValue(taskModel.getPriority())
                .verifyStatusValue(LocalizationUtils.translate("New")).verifySubjectValue(taskModel.getSubject());

        //Update Status and priority of task
        task.clickOnEdit().updateStatus("Completed")
                .updatePriority(String.valueOf(TaskPriority.MEDIUM.getName()))
                .clickOnSaveButton();

        task.verifyPriorityValue(TaskPriority.MEDIUM)
                .verifyStatusValue(LocalizationUtils.translate("Completed"));

    }

}
