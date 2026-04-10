package domain.web.featuresimpl.caseintake.inboxrecord;


import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;

import static com.codeborne.selenide.Selenide.sleep;
import static helpers.EnvironmentHelper.ENV;
import static org.testng.Assert.assertFalse;

public class VerifyAccessToAffiliateCompleteInboxRecord extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private InboxItemsPage inboxItemsPage = new InboxItemsPage();
    private TableFeature tableFeature;
    private boolean isRecordAvailable;

    public VerifyAccessToAffiliateCompleteInboxRecord(InboxComponentModel model, boolean isRecordAvailable) {
        this.model = model;
        this.isRecordAvailable = isRecordAvailable;
        tableFeature = new TableFeature(model);
    }

    @Override
    public void init() {
        new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(ItemsCategory.GENERAL.getCategory());
        inboxItemsPage.pageHeader().search(model.getInboxItem());
        for (int i = 0; i < 2; i++) {
            if (!tableFeature.isItemPresent()) {
                sleep(2000);
                Selenide.refresh();
                inboxItemsPage.pageHeader().search(model.getInboxItem());
            } else {
                break;
            }
        }
    }

    @Override
    public void execute() {
        if (isRecordAvailable) {
            tableFeature.openItem();
            CaseIntakePageFactory.getWrappedInboxItemRecord().recordPageHeader().verifyOwner(ENV.getUsGlobalBuName());
        } else {
            assertFalse(tableFeature.isItemPresent(), "Affiliate user can see inbox record with status 'Affiliate complete'");
            String inboxRecordURL = StringUtils.replace(ENV.getEnvUrl(), "my.salesforce", "lightning.force")
                    .concat("lightning/r/").concat(ENV.getCINameSpace()).concat("__Inbox__c/").concat(model.getId()).concat("/view");
            Selenide.open(inboxRecordURL);
            CaseIntakePageFactory.getWrappedInboxItemRecord().verifyToasterMessage("Access denied");
        }
    }
}