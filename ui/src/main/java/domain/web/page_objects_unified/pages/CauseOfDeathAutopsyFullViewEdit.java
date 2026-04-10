package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CauseOfDeathAutopsyFullViewEdit implements ICauseOfDeathAutopsyFullViewEdit {


    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private SelenideElement causeOfDeathNewEditParent = $("div.slds-modal__content.slds-p-around--medium");
    private SelenideElement descriAsRepo = causeOfDeathNewEditParent.$$("label").findBy(text(LocalizationUtils.translate("Description As Reported"))).parent().$x(".//input");

    private SelenideElement medDRASearchButton = causeOfDeathNewEditParent.$x(".//button[@title='" + LocalizationUtils.translate("MedDRA Launcher") + "']");
    private SelenideElement causeOfDeathAutopsyNewEditParent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(causeOfDeathAutopsyNewEditParent);

    @Override
    public ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyNewButton() {
        getCaseProcessingComponents(parent, this).clickGridNewButton("Cause of Death / Autopsy");
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridLink(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridLink("Cause of Death / Autopsy", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridEditIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridEditIcon("Cause of Death / Autopsy", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridDeleteIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridDeleteIcon("Cause of Death / Autopsy", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit selectCauseOfDeathAutopsyResult(String deathAutopsyResultValue) {
        getCaseProcessingComponents(parent, "Cause of Death / Autopsy Result", this).selectItem(deathAutopsyResultValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit setDescriptionAsReported(String descriptionValue) {
        descriAsRepo.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).setValue(descriptionValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit setDescriptionAsReportedAndPressEnter(String descriptionAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.DESCRIPTION_AS_REPORTED, descriptionAsReported);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit checkMedDRALLTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "MedDRA LLT");
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit checkMedDRAPTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "MedDRA PT");
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    @Override
    public IPatientFullView clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientFullViewPage();
    }
}
