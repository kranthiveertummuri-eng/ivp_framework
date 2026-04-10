package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

public class OpenIntakeWorklistFeature extends IntakeRecordBaseFeature implements Feature {

    private String itemsCategory;

    public OpenIntakeWorklistFeature(String category) {
        this.itemsCategory = category;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openIntakeListView(itemsCategory);
    }

}
