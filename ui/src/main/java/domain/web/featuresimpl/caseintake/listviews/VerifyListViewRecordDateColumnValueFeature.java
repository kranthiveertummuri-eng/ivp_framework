package domain.web.featuresimpl.caseintake.listviews;

import data.enums.caseintake.TableDateColumn;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class VerifyListViewRecordDateColumnValueFeature implements Feature {

    private String itemName;
    private TableDateColumn tableDateColumn;
    private IInboxItemsPage itemsPage;
    private LocalDateTime expectedDateTime;

    public VerifyListViewRecordDateColumnValueFeature(String itemName, TableDateColumn column, LocalDateTime expectedDateTime) {
        this.itemName = itemName;
        this.tableDateColumn = column;
        this.expectedDateTime = expectedDateTime;
    }

    @Override
    public void init() {
        itemsPage = CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public void execute() {
        JavaScriptFunction.waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
        String dateValueString = itemsPage.getItemColumnValue(itemName, tableDateColumn.getColumn());
        LocalDateTime actualUiValue = LocalDateTime.parse(dateValueString, tableDateColumn.getFormatter());
        Assert.assertEquals(actualUiValue, expectedDateTime.truncatedTo(ChronoUnit.MINUTES));
    }
}
