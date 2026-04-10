package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.openqa.selenium.Keys;
import utils.EnumUtil;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Selenide.*;
import static data.constans.UIStrings.SAVE;
import static data.enums.caseintake.Elements.*;
import static utils.JavaScriptFunction.jsClick;

public class ParentOverlay implements IParentOverlay {

    private final SelenideElement parent = $$("h1").find(Condition.ownText("Parent")).closest(".modal-container"),
            dateOfBirth = parent.$x(".//label[text()='Date of Birth']").parent().$x(".//input"),
            age = parent.$x(".//label[text()='Age at Onset']").parent().$x(".//input"),
            unit = parent.$x(".//label[text()='Unit']").parent().$x(".//input"),
            gender = parent.$x(".//label[text()='Gender']").parent().$x(".//input"),
            pregnant = parent.$x(".//label[text()='Pregnant']").parent().$x(".//button"),
    lastMenstrualPeriod = parent.$x(".//label[text()='Last Menstrual Period']").parent().$x(".//input"),
    dueDate = parent.$x(".//label[text()='Due Date']").parent().$x(".//input");
    private final ICPOverlayTemplate parentOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement cancelButton = parent.$$("button").find(Condition.exactText("Cancel")),
            saveButton = parent.$x(".//button[text()='"+ LocalizationUtils.translate(SAVE) +"']");

    @Override
    public IParentOverlay fillDateOfBirth(String dateOfBirthValue) {
        dateOfBirth.setValue(dateOfBirthValue);
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillAge(int ageValue) {
        age.setValue(String.valueOf(ageValue));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillUnit(String unitValue) {
        unit.setValue(unitValue);
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillGender(String genderType) {
        gender.setValue(genderType);
        actions().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        sleep(5000);
        saveButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IParentOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> parentOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> parentOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> parentOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> parentOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyComboboxFieldsDisabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> parentOverlay.verifyComboboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyComboboxFieldsEnabled() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> parentOverlay.verifyComboboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyTextareaFieldsNotVisible() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> parentOverlay.verifyTextAreaFieldNotVisible(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyComboboxFieldsNotVisible() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> parentOverlay.verifyComboboxFieldNotVisible(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyInputFieldsNotVisible() {
        EnumUtil.getEnumString(ParentOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> parentOverlay.verifyInputFieldNotVisible(r.getName()));
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyAllFieldsDisabled() {
        verifyInputFieldsDisabled();
        verifyComboboxFieldsDisabled();
        verifyTextareaFieldsDisabled();
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay verifyAllFieldsEnabled() {
        verifyInputFieldsEnabled();
        verifyComboboxFieldsEnabled();
        verifyTextareaFieldsEnabled();
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillLastMenstrualPeriod(String lastMenstrualPeriodValue) {
        lastMenstrualPeriod.setValue(lastMenstrualPeriodValue);
                return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillDueDate(String dueDateValue) {
        dueDate.setValue(dueDateValue);
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IParentOverlay fillPregnant() {

       pregnant.execute(jsClick());

        sleep(2000);
        actions().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Getter
    @AllArgsConstructor
    public enum ParentOverlayFields {
        INITIALS(INPUT.getName(), "Initials"),
        DATE_OF_BIRTH(INPUT.getName(), "Date of Birth"),
        AGE(INPUT.getName(), "Age"),
        AGE_GROUP(INPUT.getName(), "Age Group"),
        GENDER(INPUT.getName(), "Gender"),
        WEIGHT(INPUT.getName(), "Weight"),
        HEIGHT(INPUT.getName(), "Height"),
        PREGNANT(COMBOBOX.getName(), "Pregnant"),
        LAST_MENSTRUAL_PERIOD(INPUT.getName(), "Last Menstrual Period"),
        BREASTFEEDING(INPUT.getName(), "Breastfeeding"),
        ETHIMICITY(INPUT.getName(), "Ethnicity"),
        COMMENTS(TEXTAREA.getName(), "Comments"),
        DATE_DUE(INPUT.getName(), "Due Date"),
        PREGNANCY_TYPE(COMBOBOX.getName(), "Pregnancy Type"),
        NUMBER_OF_FETUS(INPUT.getName(), "Number of Fetus(es)"),
        GESTATION_PERIOD(INPUT.getName(), "Gestation Period");

        public final String key;
        public final String name;
    }
}
