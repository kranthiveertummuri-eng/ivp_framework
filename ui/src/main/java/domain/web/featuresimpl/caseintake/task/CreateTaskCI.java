package domain.web.featuresimpl.caseintake.task;

import data.models.caseintake.TaskComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

public class CreateTaskCI implements Feature {
    private TaskComponentModel taskModel;


    public CreateTaskCI(TaskComponentModel taskModel) {
        this.taskModel = taskModel;
    }

    @Override
    public void init() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openTaskOverlay();


    }

    @Override
    public void execute() {
        ITaskOverlay taskOverlay = CaseIntakePageFactory.getWrappedTaskOverlay();
        if (Objects.nonNull(taskModel.getSubject()))
            taskOverlay.populateSubject(taskModel.getSubject());
        if (Objects.nonNull(taskModel.getPriority()))
            taskOverlay.selectPriorityCI(taskModel.getPriority().getName());
        if (Objects.nonNull(taskModel.getDescription()))
            taskOverlay.populateDescription(taskModel.getDescription());
        if (Objects.nonNull(taskModel.getAssignedUser()))
            taskOverlay.changeUser(taskModel.getAssignedUser());
        taskOverlay.save();
    }
}
