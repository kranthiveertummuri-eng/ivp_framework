package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

public class OpenInboxWorklistFeature extends InboxItemBaseFeature implements Feature {

    private String itemsCategory;

    public OpenInboxWorklistFeature(String category) {
        this.itemsCategory = category;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openInboxItemsPage(itemsCategory);
    }
}
