package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.IHospitalizationFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class EventHospitalizationsOverlay implements IEventHospitalizationsOverlay {

    SelenideElement parent = $$x(".//*").find(ownText("Event Hospitalization")).closest(".slds-modal__container"),
            saveButton = $x("//button[text()='" + LocalizationUtils.translate(Button.SAVE.getName()) + "']"),
            cancelButton = parent.$$("button").find(Condition.exactText("Cancel")),
            hospitalizationDuration = parent.$x(".//label[text() = 'Hospitalization Duration']/following-sibling::div//input"),
            unit = parent.$x(".//label[text() = 'Hospitalization Duration [Unit]']/following-sibling::div//input"),
            startDate = $x(".//label[text() = '" + LocalizationUtils.translate("Hospitalization Start Date") + "']/following-sibling::div//input"),
            endDate = $x(".//label[text() = '" + LocalizationUtils.translate("Hospitalization End Date") + "']/following-sibling::div//input");

    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(ACTIVE_WINDOW_PARENT);

    private final GridComponent gridComponent = new GridComponent(ACTIVE_WINDOW_PARENT);

    @Override
    public IEventHospitalizationsOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }

    @Override
    public IEventHospitalizationsOverlay save() {
        saveButton.shouldBe(enabled, Duration.ofSeconds(15)).execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IHospitalizationFullView clickOnEventHospitalizationInGrid(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.EVENT_HOSPITALIZATIONS.getText()), productName));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.EVENT_HOSPITALIZATIONS.getText()), productName);
        return UnifiedPageFactory.getHospitalizationFullview();
    }


    @Override
    public IEventHospitalizationsOverlay verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue) {
        fullViewEditComponent.turnNFToggleOn(label);
        List<String> actual = fullViewEditComponent.getPickListValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
        Assert.assertEquals(actual, nfValues);
        fullViewEditComponent.setValueToComboBoxField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return CaseIntakePageFactory.getEventHospitalizationOverlay();

    }

    @Override
    public IEventHospitalizationsOverlay verifyAndSelectHospitalNameNFValues(String label, List<String> nfValues, String nfValue) {
        fullViewEditComponent.turnNFToggleOn(label);
        List<String> actual = fullViewEditComponent.getSelectPicklistValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
        Assert.assertEquals(actual, nfValues);
        fullViewEditComponent.setValueToSelectField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return CaseIntakePageFactory.getEventHospitalizationOverlay();

    }


    @Override
    public IEventHospitalizationsOverlay cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IEventHospitalizationsOverlay fillDuration(String duration) {
        hospitalizationDuration.clear();
        hospitalizationDuration.setValue(duration);
        unit.setValue("Day");
        SeleniumUtils.selectFirstItemFromDropDown();
        return this;
    }

    @Override
    public IEventHospitalizationsOverlay fillStartDate(String duration) {
        startDate.clear();
        startDate.setValue(duration);
        return this;
    }

    @Override
    public IEventHospitalizationsOverlay fillEndDate(String duration) {
        endDate.clear();
        endDate.setValue(duration);
        return this;
    }

    @Override
    public IEventHospitalizationsOverlay verifyWarningMessage(String hospitalizationField, String errorMessage) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text()]", hospitalizationField);
        parent.$x(errorLocator).shouldBe(cssValue("color", "rgba(255, 181, 52, 1)"))
                .shouldBe(ownText(errorMessage));
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }
}