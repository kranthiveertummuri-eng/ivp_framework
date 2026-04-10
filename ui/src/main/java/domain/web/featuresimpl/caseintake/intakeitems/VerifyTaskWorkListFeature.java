package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.TaskComponentModel;
import org.openqa.selenium.By;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyTaskWorkListFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private TaskComponentModel taskModel;

    public VerifyTaskWorkListFeature(TaskComponentModel taskModel) {
        this.taskModel = taskModel;
    }

    @Override
    public void init() {
        page = openTaskWorkList(ItemsCategory.ALL_TASKS, taskModel);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.verifyRow(getRow());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (taskModel.getSubject() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Subject")
                            .type(CellType.CONTENT)
                            .value(taskModel.getSubject())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (taskModel.getAssignedUser() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Assigned To")
                            .type(CellType.CONTENT)
                            .value(taskModel.getAssignedUser())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (taskModel.getPriority() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Priority")
                            .type(CellType.CONTENT)
                            .value(taskModel.getPriority().getName())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        return row.build();
    }
}