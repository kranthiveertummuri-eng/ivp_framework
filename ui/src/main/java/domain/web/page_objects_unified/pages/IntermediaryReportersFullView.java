package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static data.sobjectfields.IntermediaryReporterFields.INTERMEDIARY_REPORTER_SOBJECT_NAME;
import static utils.SeleniumUtils.INLINE_CENTER;


public class IntermediaryReportersFullView implements IIntermediaryReportersFullView {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    SelenideElement fullViewTabParent = $x("(//div[./article/div/p[contains(@id, '" + INTERMEDIARY_REPORTER_SOBJECT_NAME + "')]])[last()]");

    private SelenideElement centralCSRTab(String csrNumber) {
        return $x(".//div[@role='tablist'][contains(@class, 'slds-sub-tabs')]//a[@title='" + csrNumber + "']");
    }

    @Override
    public IIntermediaryReportersFullView verifyFullViewFormOpen() {
        TimeUtils.tryWaitUntil(() -> fullViewTabParent.isDisplayed(), TimeUtils.TIMEOUT_XL);
        Assert.assertTrue(fullViewTabParent.isDisplayed(), "Intermediary Reporter Full View is not open");
        return UnifiedPageFactory.getIntermediaryReportersFullView();
    }

    @Override
    public IIntermediaryReportersFullView verifyFullViewFormClose() {
        TimeUtils.tryWaitUntil(() -> !fullViewTabParent.exists(), TimeUtils.TIMEOUT_XL);
        Assert.assertFalse(fullViewTabParent.exists(), "Intermediary Reporter Full View is not closed");
        return UnifiedPageFactory.getIntermediaryReportersFullView();
    }

    @Override
    public ICaseDetails navigateToCentralCsrTab(String recordNumber) {
        centralCSRTab(recordNumber)
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IIntermediaryReportersFullView verifyTitle(String value) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.TITLE__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_DETAILS.getLocalizedLabel()).equals(value));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.TITLE__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_DETAILS.getLocalizedLabel()), value);
        return UnifiedPageFactory.getIntermediaryReportersFullView();
    }
}
