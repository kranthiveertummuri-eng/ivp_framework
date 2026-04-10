package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;
import utils.WaitUtils;

import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;


public class InboxRecordBaseFeature {

    private IGlobalHeader globalHeader = CaseIntakePageFactory.getWrappedGlobalHeader();

    public IInboxItemRecordPage openInboxItemRecordPage(ItemsCategory category, InboxComponentModel model) {
        TableFeature tableFeature = new TableFeature(model);
        if (!globalHeader.isTabOpen(model.getInboxItem())) {
            globalHeader.closeAllTabs();
            if (model.getId() != null && !model.getId().isEmpty()) {
                globalHeader.navigateToInboxById(model.getId());
            } else {
                new NavigationMenu()
                        .openInboxItem()
                        .pageHeader()
                        .openCategory(category.getCategory());
                waitForHTML();
                globalHeader.closeAllTabs();
                tableFeature.searchRecord(model.getInboxItem());
                tableFeature.openItem();
            }
        } else {
            globalHeader.clickTab(model.getInboxItem());
        }
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    public IInboxItemRecordPage changeStatus(ItemsCategory category, InboxComponentModel model, String status) {
        IInboxItemsPage page = new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(category.getCategory());

        page.pageHeader().search(model.getInboxItem());
        new GlobalHeader().closeAllTabs();
        new TableFeature(model).selectInboxItemStatus(status);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    public IInboxItemsPage openInboxListView(ItemsCategory category) {
        waitForHTML();
        new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(category.getCategory());
        waitForHTML();
        globalHeader.closeAllTabs();
        waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}
