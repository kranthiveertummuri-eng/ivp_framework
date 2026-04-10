package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.TableColumns;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class TableListFeature {

    private final List<InboxComponentModel> models;

    public TableListFeature(List<InboxComponentModel> models) {
        this.models = models;
    }

    public void verifyInboxItemsPresent() {
        List<Cell> cells = new ArrayList<>();
        models.forEach(m -> cells.add(Cell.builder()
                .columnName(TableColumns.INBOX_ITEM.getColumn())
                .type(CellType.CONTENT)
                .value(m.getInboxItem())
                .subLocator(new GridLocator(By.cssSelector("a")))
                .build()
        ));

        List<Row> rows = new ArrayList<>();

        cells.forEach(c -> rows.add(Row.builder().cell(c).build()));

        CaseIntakePageFactory.getWrappedInboxItems().verifyRecords(rows);
    }
}
