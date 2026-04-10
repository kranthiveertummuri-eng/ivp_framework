package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;

public class TherapyDateFullViewEdit implements ITherapyDateFullViewEdit {
    private final SelenideElement parent = $x("(//section[contains(@class,'tabContent active')] | //div[contains(@class,'modal-body')])");

    private final SelenideElement therapyStDt = $x("//label[text()='"+LocalizationUtils.translate("Therapy Start Date")+"']/parent::*//input");
    private final SelenideElement therapyEndDt = $x("//label[text()='"+LocalizationUtils.translate("Therapy End Date")+"']/parent::*//input");
    private SelenideElement productNewEditParent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(productNewEditParent);

    @Override
    public ITherapyDateFullViewEdit clickOnNewButton() {
        SelenideElement gridNewBtn = $x("//*[contains(text(), '" + LocalizationUtils.translate("Therapy Dates") + "')]/ancestor::header//button[@title='"+LocalizationUtils.translate("New")+"']");
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return UnifiedPageFactory.getTherapyDateFullViewEditPage();
    }

    @Override
    public ITherapyDateFullViewEdit setTherapyStartDate(String startDate) {
        therapyStDt.shouldBe(Condition.visible, Duration.ofSeconds(30)).clear();
        therapyStDt.setValue(startDate);
        return UnifiedPageFactory.getTherapyDateFullViewEditPage();
    }


    @Override
    public ITherapyDateFullViewEdit verifyDATEErrorMessage(String dvcMessage) {

        $x("//*[text()='"+dvcMessage+"']")
                .shouldBe(visible,Duration.ofSeconds(25))
                .scrollIntoView(SeleniumUtils.INLINE_CENTER)
                .exists();

        return UnifiedPageFactory.getTherapyDateFullViewEditPage();
    }

    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ITherapyDateFullViewEdit setTherapyEndDate(String endDate) {
        therapyEndDt.shouldBe(Condition.visible, Duration.ofSeconds(30)).clear();
        therapyEndDt.setValue(endDate);
        return UnifiedPageFactory.getTherapyDateFullViewEditPage();
    }

    @Override
    public ITherapyDateFullViewEdit setDeviceTherapyDuration(String duration, String durationUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Device Therapy Duration", duration, durationUnit);
        return UnifiedPageFactory.getTherapyDateFullViewEditPage();
    }
}
