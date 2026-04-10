package domain.web.pageobjects.overlays.caseintake;

public interface IEditTask {

    IEditTask updateStatus(String Status);

    IEditTask updatePriority(String Priority);

    ITask clickOnSaveButton();
}
