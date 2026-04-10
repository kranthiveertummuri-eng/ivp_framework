package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.By;

import java.util.List;

public class VerifyEventCodingValueFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<String> columns;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay event;
    private EventComponentModel eventModel;

    public VerifyEventCodingValueFeature(InboxComponentModel model, EventComponentModel eventModel, List<String> columns) {
        this.model = model;
        this.columns = columns;
        this.eventModel = eventModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseEventComponent().verifyTableColumns(columns)
                .verifyCodedStatus(getRow(), eventModel.isCoded());
        page.getCaseEventComponent().openRelatedRecord(getRow())
                .verifyHierarchyFields(eventModel.isCoded());
        page.closeLastWindow();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName("Event As Reported")
                .type(CellType.CONTENT)
                .value(eventModel.getEventAsReported())
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}