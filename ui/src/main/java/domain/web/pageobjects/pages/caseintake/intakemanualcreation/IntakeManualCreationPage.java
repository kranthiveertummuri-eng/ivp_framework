package domain.web.pageobjects.pages.caseintake.intakemanualcreation;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.page_objects_unified.overlays.INoticeOverlay;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.assertj.core.api.Assertions;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.CANCEL;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class IntakeManualCreationPage extends AbstractPage implements IIntakeManualCreationPage {

    private final SelenideElement parent = $(".active div.active.oneWorkspace"),
            initialParent = $x("//div[@class = 'custom-validity-system_exceptions_section']"),
            submitButton = $x("//button[text()='" + Button.SUBMIT.getName() + "']"),
            cancelButton = $$("button").findBy(exactText(CANCEL.getName())),
            noticeButton1 = $x("//button[contains(@name,'CSR_Version')]");

    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);

    @Override
    public ICaseOverviewComponent<IntakeManualCreationPage> getCaseOverviewComponent() {
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }

    @Override
    public IInitialFollowUpOverlay getInitialFollowUp() {
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        submitButton.shouldBe(enabled).execute(jsClick());
        waitForHTML(Duration.ofSeconds(120));
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeManualCreationPage cancel() {
        cancelButton.shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public IIntakeManualCreationPage verifyCancelDisplayed() {
        SeleniumUtils.verifyElementDisplayed(cancelButton, true);
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public IIntakeManualCreationPage verifyInitialFollowUpBorderRed() {
        Assertions.assertThat(initialParent.getCssValue("border"))
                .describedAs("Initial Follow Up should be red")
                .contains("rgb(209, 15, 15)");
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public INoticeOverlay openNoticeOverlay() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        noticeButton1.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public IIntakeManualCreationPage verifyFieldErrorMessage(String field, String errorMessage) {
        parent.$x(".//flowruntime-screen-field//flowruntime-screen-field[.//text()='"+ field+"']//p/span")
                        .shouldHave(Condition.exactText(LocalizationUtils.translate(errorMessage)));
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public IIntakeManualCreationPage verifyFutureDateFieldErrorMessage(String field, String errorMessage) {
        Assert.assertEquals(fullViewEditComponent.getFieldWarningMessage(field), LocalizationUtils.translate(errorMessage));
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }
}