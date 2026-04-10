package domain.web.pageobjects.overlays.caseintake;

import data.picklists.TaskPriority;

public interface ITask {

    ITask verifySubjectValue(String subject);
    ITask verifyStatusValue(String status);
    ITask verifyDescriptionValue(String description);
    ITask verifyCreatedByValue(String createdBy);
    ITask verifyPriorityValue(TaskPriority priority);

    IEditTask clickOnEdit();

}
