package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.TaskPriority;

public interface ITaskOverlay {

    ITaskOverlay save();

    ITaskOverlay verifyPopupOpen();

    ITaskOverlay verifyPriorityErrorMessage(boolean isDisplayed);

    ITaskOverlay populateSubject(String value);

    ITaskOverlay populateDescription(String value);

    ITaskOverlay selectPriority(TaskPriority value);

    ITaskOverlay changeUser(String userName);

    ITaskOverlay selectPriorityCI(String value);
}
