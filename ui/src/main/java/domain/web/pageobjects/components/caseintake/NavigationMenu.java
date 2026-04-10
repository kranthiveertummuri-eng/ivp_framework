package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.ILocalCaseItemsPage;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static data.enums.caseintake.NavigationMenuItems.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class NavigationMenu implements INavigationMenu {

    private final SelenideElement parent = $("div.navLeft"),
            navigation = parent.$(".navMenu button"),
            navigationIcon = parent.$("lightning-primitive-icon"),
            selectedItem = parent.$(".selectedListItem a span");

    private final ElementsCollection menuItems = parent.$$("span.menuLabel");


    private void openNavigationMenu() {
        navigation.shouldBe(Condition.enabled).execute(jsClick());
    }

    @Override
    public IInboxItemsPage openInboxItem() {
        if (selectedItem.text().equals(INBOX_ITEMS.getMenuItem()) || selectedItem.text().equals(INBOX_ITEMS.getJpMenuItem())) {
            selectedItem.click();
        } else {
            openNavigationMenu();
            menuItems.shouldHave(sizeGreaterThan(1))
                    .findBy(or("Menu Item",
                            exactText(INBOX_ITEMS.getMenuItem()),
                            exactText(INBOX_ITEMS.getJpMenuItem())))
                    .click();
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public ICaseItemsPage openCaseItem() {
        if (selectedItem.text().equals(CASES.getMenuItem()) || selectedItem.text().equals(CASES.getJpMenuItem())) {
            selectedItem.shouldBe(enabled).execute(jsClick());
        } else {
            openNavigationMenu();
            menuItems.shouldHave(sizeGreaterThan(1))
                    .findBy(or("Menu Item", exactText(CASES.getMenuItem()), exactText(CASES.getJpMenuItem())))
                    .execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedCPItems();
    }
    @Override
    public ILocalCaseItemsPage openCSRLocalItem() {
        if (selectedItem.text().equals(CSR_LOCAL.getMenuItem()) || selectedItem.text().equals(CSR_LOCAL.getJpMenuItem())) {
            selectedItem.shouldBe(enabled).execute(jsClick());
        } else {
            openNavigationMenu();
            menuItems.shouldHave(sizeGreaterThan(1))
                    .findBy(or("Menu Item", exactText(CSR_LOCAL.getMenuItem()), exactText(CSR_LOCAL.getJpMenuItem())))
                    .execute(jsClick());
        }
        return UnifiedPageFactory.getLocalCaseItemsPage();
    }

    @Override
    public IInboxItemsPage openIntakeItem() {
        if (selectedItem.text().equals(INTAKE_ITEMS.getMenuItem()) || selectedItem.text().equals(INTAKE_ITEMS.getJpMenuItem())) {
            selectedItem.click();
        } else {
            Selenide.sleep(1000);
            openNavigationMenu();
            menuItems.findBy(or("Menu Item", exactText(INTAKE_ITEMS.getMenuItem()), exactText(INTAKE_ITEM.getMenuItem()), exactText(INTAKE_ITEMS.getJpMenuItem()))).execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage openTasksItem() {
        if (selectedItem.text().equals(TASKS.getMenuItem())) {
            selectedItem.click();
        } else {
            Selenide.sleep(1000);
            openNavigationMenu();
            menuItems.findBy(or("Menu Item", exactText(TASKS.getMenuItem()), exactText(TASKS.getJpMenuItem()))).execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage openSubmissionsItem() {
        if (selectedItem.text().equals(SUBMISSIONS.getMenuItem())) {
            selectedItem.click();
        } else {
            Selenide.sleep(1000);
            openNavigationMenu();
            menuItems.findBy(or("Menu Item", exactText(SUBMISSIONS.getMenuItem()), exactText(SUBMISSIONS.getJpMenuItem()))).execute(jsClick());
        }
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickSelectedItem() {
        selectedItem.click();
        Selenide.sleep(1000);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    public IInboxItemsPage openIntakeDashboard() {
        if (selectedItem.text().equals(INTAKE_DASHBOARD.getMenuItem()) || selectedItem.text().equals(INTAKE_DASHBOARD.getJpMenuItem())) {
            selectedItem.click();
        } else {
            openNavigationMenu();
            menuItems.shouldHave(sizeGreaterThan(1))
                    .findBy(or("Menu Item",
                            exactText(INTAKE_DASHBOARD.getMenuItem()),
                            exactText(INTAKE_DASHBOARD.getJpMenuItem())))
                    .click();
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage openAuditTrail() {
        if (selectedItem.text().equals(AUDIT_TRAIL.getMenuItem()) || selectedItem.text().equals(AUDIT_TRAIL.getJpMenuItem())) {
            selectedItem.execute(jsClick());
        } else {
            openNavigationMenu();
            menuItems.shouldHave(sizeGreaterThan(1))
                    .findBy(or("Menu Item",
                            exactText(AUDIT_TRAIL.getMenuItem()),
                            exactText(AUDIT_TRAIL.getJpMenuItem())))
                    .execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}