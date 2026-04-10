package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.TaskComponentModel;

import java.util.Objects;

public class VerifyPriorityErrorFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private TaskComponentModel taskModel;

    public VerifyPriorityErrorFeature(InboxComponentModel model, TaskComponentModel taskModel) {
        this.model = model;
        this.taskModel = taskModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .task()
                .verifyPopupOpen()
                .save()
                .verifyPriorityErrorMessage(true);
        fillTaskComponent();
    }

    private void fillTaskComponent() {
        ITaskOverlay taskOverlay = CaseIntakePageFactory.getWrappedTaskOverlay();
        if (Objects.nonNull(taskModel.getSubject()))
            taskOverlay.populateSubject(taskModel.getSubject());
        if (Objects.nonNull(taskModel.getPriority()))
            taskOverlay.selectPriority(taskModel.getPriority());
        if (Objects.nonNull(taskModel.getAssignedUser()))
            taskOverlay.changeUser(taskModel.getAssignedUser());
        taskOverlay.save();
    }
}