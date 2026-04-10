package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.openqa.selenium.Keys;
import org.testng.Assert;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;

public class SubstanceInformationEditPage implements ISubstanceInformationEditPage {
    private final SelenideElement parent = ACTIVE_WINDOW_PARENT;
    private final SelenideElement strength_txt = parent.$x(".//label[text()='Strength']/parent::*//input");
    private final SelenideElement strengthUnit = parent.$x(".//label[text()='Strength [Unit]']/parent::*//button[@role]");
    private final SelenideElement strength_name = parent.$x(".//label[text()='Substance Name']/parent::*//input");
    private final SelenideElement substanceSaveButton = parent.$x(".//button[text()='Save']");
    private final SelenideElement substanceCancelButton = parent.$x(".//button[text()='Cancel']");
    private final SelenideElement substanceUnit = $x("//label[contains(text(),'Unit')]/parent::*//input");

    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);

    @Override
    public ISubstanceInformationEditPage verifyFieldIsDisableSubstanceName() {
        strength_name.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(disabled);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
    @Override
    public ISubstanceInformationEditPage verifyFieldIsDisableStrength() {
        strength_txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(disabled);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
    @Override
    public ISubstanceInformationEditPage verifyFieldIsDisableStrengthUnit() {
        strengthUnit.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(disabled);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage enterSubstanceStrength(String strength) {
        fullViewEditComponent.setValueToInputField(UIStrings.STRENGTH, strength);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
    @Override
    public ISubstanceInformationEditPage enterSubstanceStrengthUnit(String unit) {
        fullViewEditComponent.setValueToComboBoxField(UIStrings.STRENGTH_UNIT_WITH_BRACKETS, unit);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
  @Override
    public ISubstanceInformationEditPage verifySubstanceTermIdVersionMaxLength(String expected) {
        String actual = fullViewEditComponent.getFieldTextMaxLength(UIStrings.SUBSTANCE_TERMID_VERSION);
        Assert.assertEquals(actual,expected,"max length is -->  "+actual);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage enterSubstanceTermIdVersion(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.SUBSTANCE_TERMID_VERSION,value);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage enterSubstanceTermId(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.SUBSTANCE_TERMID,value);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

  @Override
    public ISubstanceInformationEditPage verifySubstanceTermIdMaxLength(String expected) {
        String actual = fullViewEditComponent.getFieldTextMaxLength(UIStrings.SUBSTANCE_TERMID);
        Assert.assertEquals(actual,expected,"max length is -->  "+actual);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

  @Override
    public ISubstanceInformationEditPage verifySubstanceNameMaxLength(String expected) {
        String actual = fullViewEditComponent.getFieldTextMaxLength(UIStrings.SUBSTANCE_NAME);
        Assert.assertEquals(actual,expected,"max length is -->  "+actual);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

  @Override
    public ISubstanceInformationEditPage verifyStrengthNumericField() {
        String actual = fullViewEditComponent.getFieldTextInputMode(UIStrings.STRENGTH);
        Assert.assertEquals(actual,"decimal", "Wrong input mode");
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

  @Override
    public ISubstanceInformationEditPage verifyStrengthUnitValues(List<String> expected) {
        List<String> actual = fullViewEditComponent.getPickListValues(UIStrings.STRENGTH_UNIT_WITH_BRACKETS);
        Assert.assertEquals(actual.size(),expected.size(), "Wrong picklist values for - " + UIStrings.STRENGTH_UNIT);
      List<String> sorted = expected.stream().map(i -> i.replaceAll("[\\[\\]]", "")).map(i -> {
          if (i.length() > 25)
              return i.split(" ")[0];
          else return i;
      }).map(i->i.toLowerCase()).collect(Collectors.toList());
      List<String> collect = actual.stream().map(i -> i.toLowerCase()).collect(Collectors.toList());
      Collections.sort(sorted);
      Collections.sort(collect);
      Assert.assertEquals(collect, sorted);

      return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage enterSubstanceName(String name) {
        fullViewEditComponent.setValueToInputField(UIStrings.SUBSTANCE_NAME, name);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage selectSubstanceUnit(String unit) {
        getCaseProcessingComponents(ACTIVE_WINDOW_PARENT,
                UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(),
                this).selectItem(unit);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationEditPage clickOnSustanceSaveButton() {
        substanceSaveButton.shouldBe(exist, Duration.ofSeconds(10)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
   @Override
    public ISubstanceInformationFullViewPage clickOnFullViewEditSaveButton() {
        substanceSaveButton.shouldBe(exist, Duration.ofSeconds(10)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public IPatientProductHistoryFullView clickOnSave() {
        substanceSaveButton.shouldBe(exist, Duration.ofSeconds(30)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public ISubstanceInformationEditPage clickOnSustanceCancelButton() {
        substanceCancelButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }


}
