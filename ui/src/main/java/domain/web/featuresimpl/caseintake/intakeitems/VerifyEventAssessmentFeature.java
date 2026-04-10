package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventProductAssessmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.By;

public class VerifyEventAssessmentFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private EventProductAssessmentComponentModel eventProductAssessmentModel;

    public VerifyEventAssessmentFeature(InboxComponentModel model, EventProductAssessmentComponentModel eventProductAssessmentModel) {
        this.model = model;
        this.eventProductAssessmentModel = eventProductAssessmentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getEventProductAssessmentComponent().verifyRowPresent(getRow());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (eventProductAssessmentModel.getProductName() != null) {
            row.cell(Cell.builder()
                    .columnName("Product Name")
                    .type(CellType.CONTENT)
                    .value(eventProductAssessmentModel.getProductName())
                    .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                    .build());
        }
        return row.build();
    }
}