package domain.web.featuresimpl.caseintake.listviews;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import utils.JavaScriptFunction;

public class VerifyInvalidJustificationColumnValueFeature extends InboxItemBaseFeature implements Feature {

    private String itemName;
    private String columnName;
    private IInboxItemsPage itemsPage;
    private String expectedValue;

    public VerifyInvalidJustificationColumnValueFeature(String itemName, String columnName, String expectedValue) {
        this.itemName = itemName;
        this.columnName = columnName;
        this.expectedValue = expectedValue;
    }

    @Override
    public void init() {
        itemsPage = CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public void execute() {
        JavaScriptFunction.waitForHTML();
        String dateValueString = itemsPage.getItemColumnValue(itemName, columnName);
        itemsPage.verifyColumnValue(dateValueString, expectedValue);
    }
}
