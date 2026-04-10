package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.sfobjects.RecordModel;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemCreation;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemPage;
import domain.web.pageobjects.pages.VigilanceAdminAppPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.vigilanceAdminApp.IAdminConsolePage;
import helpers.IntakeItemsHelper;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.TaskComponentModel;
import org.apache.commons.lang3.StringUtils;
import repository.intake.ConsumerIntakeRecordDataRepo;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.WaitUtils;
import utils.wsc.api_query.CaseQuery;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class IntakeRecordBaseFeature extends AbstractPage {

    private final IGlobalHeader globalHeader = new GlobalHeader();
    public final String intakeSearchURL = SystemProperties.getValue("sf_url") + "lightning/n/" + SystemProperties.IN_PACKAGE + "__Intake_Search_MultiLang";


    public IIntakeItemRecordPage openIntakeItemRecordPage(ItemsCategory category, InboxComponentModel model) {
        InboxComponentModel intakeModel = getIntakeByInbox(model);
        TableFeature tableFeature = new TableFeature(intakeModel);
        if (!globalHeader.isTabOpen(intakeModel.getIntakeItem())) {
            globalHeader.closeAllTabs(intakeModel.getIntakeItem());
            if (intakeModel.getId() != null && !intakeModel.getId().isEmpty()) {
                String intakeRecordURL = StringUtils.replace(ENV.getEnvUrl(), "my.salesforce", "lightning.force")
                        .concat("lightning/r/").concat(ENV.getCINameSpace()).concat("__Intake__c/").concat(intakeModel.getId()).concat("/view");
                if (!WebDriverRunner.getWebDriver().getCurrentUrl().equals(intakeRecordURL)) {
                    Selenide.open(intakeRecordURL);
                    waitForHTML();
                }
            } else {
                new NavigationMenu()
                        .openIntakeItem()
                        .pageHeader()
                        .openCategory(category.getCategory());
                waitForHTML();
                globalHeader.closeAllTabs();
                tableFeature.searchRecord(model.getInboxItem());
                tableFeature.openItem();
            }
        } else {
            globalHeader.clickTab(intakeModel.getIntakeItem());
            waitForHTML();
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    public IInboxItemsPage openIntakeListView(ItemsCategory category) {
        new NavigationMenu()
                .openIntakeItem()
                .pageHeader()
                .openCategory(category.getCategory());

        globalHeader.closeAllTabs();
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    public IInboxItemsPage openIntakeListView(String category) {
        waitForHTML();
        new NavigationMenu()
                .openIntakeItem()
                .pageHeader()
                .openCategory(category);
        waitForHTML();
        globalHeader.closeAllTabs();
        waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItems();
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


    public IIntakeItemRecordPage openIntakeItemsTable(ItemsCategory category, InboxComponentModel model) {
        if (!globalHeader.isTabOpen(model.getIntakeItem())) {
            globalHeader.closeAllTabs(model.getIntakeItem());
            new NavigationMenu()
                    .openIntakeItem()
                    .pageHeader()
                    .openCategory(category.getCategory())
                    .pageHeader()
                    .search(model.getIntakeItem());
        } else {
            globalHeader.clickTab(model.getIntakeItem());
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    public InboxComponentModel getIntakeByInbox(InboxComponentModel model) {
        if (Objects.isNull(model.getIntakeItem())) {
            RecordModel intake = new ConsumerIntakeRecordDataRepo().getIntakeByInboxId(model.getId());
            IntakeItemsHelper.IntakeItem.getIntakeItemIDs().add(intake.getId());
            return InboxComponentModel.builder()
                    .id(intake.getId())
                    .intakeItem(intake.getName())
                    .build();
        } else
            return model;
    }

    public IInboxItemsPage openTaskWorkList(ItemsCategory category, TaskComponentModel model) {
        InboxItemsPage inboxItemsPage = new InboxItemsPage();
        waitForHTML();
        globalHeader.closeAllTabs();
        new NavigationMenu()
                .openTasksItem()
                .pageHeader()
                .openCategory(category.getCategory());
        waitForHTML();
        inboxItemsPage.pageHeader()
                .search(model.getSubject());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    public IIntakeItemCreation openIntakeItemPage() {
        return new GlobalHeader()
                .openIntakeItemPage();
    }

    public IIntakeItemPage waitUntilTabWithNameClosed(String tabName) {
        SelenideElement tabLink = $x("//div[contains(@aria-label,'Subtabs')]//span[text()='" + tabName + "']/ancestor::a");
        tabLink.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    public void openCaseProcessingAppAndOpenCaseById(String caseId) {
        String appName = LocalizationUtils.translate(SfAppName.CASE_PROCESSING.getValue());
        GlobalHeader globalHeader = new GlobalHeader();
        if (!globalHeader.isCPOpen()) {
            globalHeader.openAppLauncher()
                    .openApplication(appName);
        }
        globalHeader.verifyAppName(appName);
        globalHeader.closeAllTabs();
        WaitUtils.waitForSpinnerToDisappear();
        CaseIntakePageFactory.getWrappedGlobalHeader().navigateToCaseById(caseId);
    }

    public void openCaseIntakeAppAndOpenIntakeById(String intakeId) {
        String appName = SfAppName.CASE_INTAKE.getValue();
        GlobalHeader globalHeader = new GlobalHeader();
        globalHeader.openAppLauncher()
                .openApplication(LocalizationUtils.translate(appName));
        globalHeader.verifyAppName(LocalizationUtils.translate(appName));
        JavaScriptFunction.waitForPageLoadNew();
        globalHeader.closeAllTabs();
        JavaScriptFunction.waitForPageLoadNew();
        String intakeURL = SystemProperties.getValue("sf_url") + intakeId;
        Selenide.open(intakeURL);
        waitForPageLoadNew();
        CaseIntakePageFactory.getWrappedGlobalHeader();
    }

    public void openIntakeById(String intakeId) {
        JavaScriptFunction.waitForPageLoadNew();
        globalHeader.closeAllTabs();
        JavaScriptFunction.waitForPageLoadNew();
        String intakeURL = SystemProperties.getValue("sf_url") + intakeId;
        Selenide.open(intakeURL);
        waitForPageLoadNew();
        CaseIntakePageFactory.getWrappedGlobalHeader();
    }

    public IAdminConsolePage closeActiveSubtabForCP() {
        waitForSpinnerToDisappear();
        Selenide.sleep(5000);
        SelenideElement closeTab = $x("//div[contains(@aria-label,'Subtabs')]/ul[@role=\"presentation\"]/li/a[@aria-selected=\"true\"]/parent::li//button[contains(@title,'Close')]");
        closeTab.shouldBe(visible, Duration.ofSeconds(20));
        closeTab.execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    public void waitUntilFollowUpCreated(String intakeId, AppUser user) {
        TimeUtils.tryWaitUntil(() -> {
            CaseQuery.getIntakeStatusFollowUpNotCreatedByIntakeId(intakeId, user);
            return true;
        }, TimeUtils.TIMEOUT_XXL, TimeUtils.TIMEOUT_L);
    }

    public IIntakeSearchPage openIntakeSearchPage() {
        SelenideElement errorPopup = $x("//h2[text()='Notice']/parent::header//following-sibling::Div//li[text()='You can not perform this action while the Intake Item is not In Progress Status']");
        SelenideElement okButton = $x("//button[text()='OK']");
        if (errorPopup.isDisplayed()) {
            okButton.click();
        }
        new GlobalHeader()
                .closeAllTabs();
        open(intakeSearchURL);
        return UnifiedPageFactory.getIntakeSearchPage();
    }


}
