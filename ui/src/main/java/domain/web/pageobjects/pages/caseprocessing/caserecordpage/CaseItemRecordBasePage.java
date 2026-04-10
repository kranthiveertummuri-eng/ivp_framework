package domain.web.pageobjects.pages.caseprocessing.caserecordpage;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;

import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseItemRecordBasePage extends AbstractPage {

    public IIntakeItemRecordPage openCaseItemRecordPage(ItemsCategory category, InboxComponentModel caseModel) {
        TableFeature tableFeature = new TableFeature(caseModel);
        GlobalHeader globalHeader = new GlobalHeader();

        if (!globalHeader.isTabOpen(caseModel.getCaseNumber())) {
            try {
                new NavigationMenu()
                        .openCaseItem()
                        .pageHeader()
                        .openCategory(category.getCategory());
                waitForHTML();
                globalHeader.closeAllTabs();
                String intakeRecordURL = StringUtils.replace(ENV.getEnvUrl(), "my.salesforce", "lightning.force")
                        .concat("lightning/r/").concat(ENV.getCINameSpace()).concat("Case/").concat(caseModel.getId()).concat("/view");
                Selenide.open(intakeRecordURL);
                Selenide.sleep(5000);
                waitForHTML();
//                tableFeature.searchRecord(caseModel.getCaseNumber());
//                tableFeature.openItem();
            } catch (Exception e) {
                String intakeRecordURL = StringUtils.replace(ENV.getEnvUrl(), "my.salesforce", "lightning.force")
                        .concat("lightning/r/").concat(ENV.getCINameSpace()).concat("Case/").concat(caseModel.getId()).concat("/view");
                Selenide.open(intakeRecordURL);
                Selenide.sleep(50000);
                waitForHTML();
            }
            waitForSpinnerToDisappear();
            waitForHTML();
        } else {
            globalHeader.clickTab(caseModel.getCaseNumber());
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    public ICaseItemRecordPage openCaseListView(ItemsCategory category) {
        ICaseItemsPage caseItemsPage = new NavigationMenu().openCaseItem();
        globalHeader.closeAllTabs();
        caseItemsPage.pageHeader().openCategory(category.getCategory());
        return CaseIntakePageFactory.getWrappedCaseItemRecord();
    }
}