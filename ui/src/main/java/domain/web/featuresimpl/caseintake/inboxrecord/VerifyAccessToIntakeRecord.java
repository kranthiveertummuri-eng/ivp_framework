package domain.web.featuresimpl.caseintake.inboxrecord;


import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import org.apache.commons.lang3.StringUtils;

import java.util.stream.IntStream;

import static com.codeborne.selenide.Selenide.sleep;
import static helpers.EnvironmentHelper.ENV;

public class VerifyAccessToIntakeRecord extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private InboxItemsPage inboxItemsPage = new InboxItemsPage();
    private TableFeature tableFeature;
    private boolean isRecordAvailable;

    public VerifyAccessToIntakeRecord(InboxComponentModel model, boolean isRecordAvailable) {
        this.model = model;
        this.isRecordAvailable = isRecordAvailable;
        tableFeature = new TableFeature(model);
    }

    @Override
    public void init() {
        new NavigationMenu()
                .openIntakeItem()
                .pageHeader()
                .openCategory(ItemsCategory.GENERAL.getCategory());
        sleep(10000);
        inboxItemsPage.pageHeader().search(model.getIntakeItem());
        IntStream.rangeClosed(1, 3).forEach((el) -> inboxItemsPage.clickIntakeItemColumn());
        for (int i = 0; i < 2; i++) {
            if (!tableFeature.isItemPresent()) {
                sleep(10000);
                Selenide.refresh();
                inboxItemsPage.pageHeader().search(model.getIntakeItem());
                IntStream.rangeClosed(1, 3).forEach((el) -> inboxItemsPage.clickIntakeItemColumn());
            } else {
                break;
            }
        }
    }

    @Override
    public void execute() {
        if (isRecordAvailable) {
            tableFeature.openItem();
            CaseIntakePageFactory.getWrappedIntakeItemRecord().recordPageHeader().verifyInboxName(model.getIntakeItem());
        } else {
            String inboxRecordURL = StringUtils.replace(ENV.getEnvUrl(), "my.salesforce", "lightning.force")
                    .concat("lightning/r/").concat(ENV.getCINameSpace()).concat("__Intake__c/").concat(model.getId()).concat("/view");
            Selenide.open(inboxRecordURL);
            CaseIntakePageFactory.getWrappedInboxItemRecord().verifyToasterMessage("Access denied");
        }
    }
}