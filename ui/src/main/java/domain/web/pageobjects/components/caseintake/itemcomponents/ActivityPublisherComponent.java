package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.enums.caseprocessing.CaseStage;
import data.enums.caseprocessing.TaskEnum;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.IRoutingCommentOverlay;
import domain.web.pageobjects.overlays.caseintake.RoutingCommentOverlay;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;

public class ActivityPublisherComponent implements IActivityPublisherComponent {

    private SelenideElement parentSection;
    private final SelenideElement activeWindowParent=GlobalHeader.ACTIVE_WINDOW_PARENT;

    private SelenideElement parent;
    private final ElementsCollection upcomingAndOverdueTasks = Selenide.$$x("//div[./label[text()='" + UIStrings.UPCOMING_AND_OVERDUE_TASKS + "']]//c-task-record-component//h3");
    private final ElementsCollection completedTasks = Selenide.$$x("//div[./label[text()='" + UIStrings.COMPLETED_TASKS + "']]//c-task-record-component//h3");

    private final SelenideElement refreshUpcomingAndOverdueTasks = activeWindowParent.$x(".//lightning-card[contains(@class,'upcoming-tasks-panel')]//button[text()='Refresh']");

    private SelenideElement taskDescription(String taskName) {
        return Selenide.$x(".//c-task-record-component[.//text()='" + taskName + "']//p");
    }
    public ActivityPublisherComponent(SelenideElement parent, By gridParent) {
        this.parent = parent;
        this.parentSection = activeWindowParent.$x(".//lightning-card[@class='upcoming-tasks-panel']");
    }
    public ActivityPublisherComponent() {
    }

    @Override
    public IActivityPublisherComponent selectCheckbox(TaskEnum checkboxName) {
        waitForHTML();
        SelenideElement checkbox = parentSection.$x(String.format(".//h3[.//text() = '%s']/preceding-sibling::lightning-input//input", checkboxName.getName()));
        checkbox.scrollIntoView(true);
        checkbox.shouldBe(Condition.enabled).execute(jsClick());
        checkbox.shouldBe(not(exist), Duration.ofSeconds(60));
        return UnifiedPageFactory.getWrappedIntakeItemRecord().getActivityPublisherComponent();
    }

    @Override
    public IActivityPublisherComponent selectCheckbox(TaskEnum checkboxName, String comment) {
        waitForHTML();
        SelenideElement checkbox = parentSection.$x(String.format(".//h3[.//text() = '%s']/preceding-sibling::lightning-input//input", checkboxName.getName()));
        checkbox.scrollIntoView(true);
        checkbox.shouldBe(Condition.enabled).execute(jsClick());
        new RoutingCommentOverlay().typeComment(comment).save();
        checkbox.shouldBe(not(exist), Duration.ofSeconds(60));
        return this;
    }
    @Override
    public IRoutingCommentOverlay selectLastStepStageCheckbox(TaskEnum checkboxName) {
        waitForHTML();
        SelenideElement checkbox = parentSection.$x(String.format(".//h3[.//text() = '%s']/preceding-sibling::lightning-input//input", checkboxName.getName()));
        checkbox.scrollIntoView(true);
        checkbox.shouldBe(Condition.enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }

    @Override
    public IActivityPublisherComponent verifyCompletedStage(CaseStage stage) {
        SelenideElement stageElement = $x(String.format(".//div[@data-stagelabel = '%s' and @class = 'slds-path__item slds-is-complete']", stage.getName()));
        stageElement.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(90));
        return this;
    }
    @Override
    public IActivityPublisherComponent verifyCurrentCaseStage(String stage) {
        SelenideElement stageElement = $x(String.format(".//div[@data-stagelabel = '%s' and @class = 'slds-path__item slds-is-current slds-is-active']", stage));
        TimeUtils.tryWaitUntil(() -> stageElement.scrollIntoView(INLINE_CENTER).exists(), TimeUtils.TIMEOUT_XXL);
        waitForHTML();
        Assert.assertTrue(stageElement.exists(), String.format("Current Case Stage is not '%s'", stage));
        return this;
    }
    @Deprecated // this page is for tasks widget, use ICPRecordPageHeader verifyPathComponentTexts() instead
    @Override
    public IActivityPublisherComponent verifyCaseStagePath(List<String> stages) {
        ElementsCollection stageElements = $$x(".//div[contains(@class, 'PathComponent')]//div[@role='presentation'][contains(@class, 'slds-path__item')]");
        TimeUtils.tryWaitUntil(() -> !stageElements.last().scrollIntoView(INLINE_CENTER).getValue().isEmpty(), TimeUtils.TIMEOUT_XXL);
        waitForHTML();
        Assert.assertEquals(stageElements.texts(), stages);
        return this;
    }

    @Override
    public IActivityPublisherComponent verifyIfTaskIsPresentInUpcomingAndOverdueTasks(String taskName, boolean shouldBePresent) {
        TimeUtils.tryWaitUntil(() -> !upcomingAndOverdueTasks.isEmpty());
        TimeUtils.tryWaitUntil(() -> upcomingAndOverdueTasks.texts().contains(taskName) == shouldBePresent, TimeUtils.TIMEOUT_XXL);
        upcomingAndOverdueTasks.last().scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(upcomingAndOverdueTasks.texts().contains(taskName), shouldBePresent, taskName + " State is not as expected");
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getActivityPublisherComponent();
    }

    @Override
    public IActivityPublisherComponent verifyIfTaskIsPresentInCompletedTasks(String taskName, boolean shouldBePresent) {
        TimeUtils.tryWaitUntil(() -> !completedTasks.isEmpty());
        completedTasks.last().scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(completedTasks.texts().contains(taskName), shouldBePresent, taskName + " State is not as expected");
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getActivityPublisherComponent();
    }
    @Override
    public IActivityPublisherComponent verifyTaskDescriptionContainsText(String taskName, String text) {
        Selenide.refresh();
        UnifiedPageFactory.getCaseDetailsPage()
                .waitUntilLoaded();
        JavaScriptFunction.waitForPageLoadNew();
        JavaScriptFunction.waitForHTML();
        TimeUtils.tryWaitUntil(() -> !taskDescription(taskName).getText().isEmpty());
        upcomingAndOverdueTasks.last().scrollIntoView(INLINE_CENTER);
        Assert.assertTrue(taskDescription(taskName).scrollIntoView(INLINE_CENTER).getText().contains(text), taskName + " task description does not contains text " + text);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getActivityPublisherComponent();
    }

    @Override
    public IActivityPublisherComponent verifyCurrentCaseOwner(String owner) {
        SelenideElement caseOwner = $x(String.format(".//p//lightning-formatted-text[@title = 'Owner: %s']", owner));
        TimeUtils.tryWaitUntil(() -> caseOwner.scrollIntoView(INLINE_CENTER).exists(), TimeUtils.TIMEOUT_XXL);
        waitForHTML();
        Assert.assertTrue(caseOwner.exists(), String.format("Current Case Owner is not '%s'", owner));
        return this;
    }

    @Override
    public IActivityPublisherComponent clickRefresh() {
        Selenide.sleep(10000);
        refreshUpcomingAndOverdueTasks
                .shouldBe(exist)
                .click();
        WaitUtils.waitForSpinnerToDisappear();
        return this;
    }

}