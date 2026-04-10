package domain.web.featuresimpl.caseintake.search;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.IGlobalSearch;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;

public class OpenGlobalSearchItemAndVerifyErrorMessage implements Feature {

    private IGlobalSearch globalSearch;
    private String itemName;
    private boolean shouldExist;

    public OpenGlobalSearchItemAndVerifyErrorMessage(String itemName) {
        this(itemName, true);
    }

    public OpenGlobalSearchItemAndVerifyErrorMessage(String itemName, boolean shouldExist) {
        this.itemName = itemName;
        this.shouldExist = shouldExist;
    }

    @Override
    public void init() {
        globalSearch = CaseIntakePageFactory.getWrappedGlobalSearchComponent();
    }

    @Override
    public void execute() {
        boolean isItemPresent = globalSearch.searchForItem(itemName);
        Assert.assertEquals(isItemPresent, shouldExist);
        globalSearch.openSearchedInbox(itemName)
                .verifyToasterMessage("You cannot open this record as this record's Business Unit is not the same that you have logged in to. " +
                        "To view this record, Switch to the corresponding Business Unit.");
    }
}
