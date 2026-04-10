package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.LightingCheckbox;
import domain.web.pageobjects.components.caseintake.LightingCombobox;
import domain.web.pageobjects.components.caseintake.LightningInput;
import domain.web.pageobjects.components.caseintake.LightningTextArea;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import static com.codeborne.selenide.Condition.exactText;
import static utils.JavaScriptFunction.jsClick;

public class CPOverlayTemplate implements ICPOverlayTemplate {
    private final SelenideElement parent, saveButton, cancelButton;

    public CPOverlayTemplate(SelenideElement parent) {
        this.parent = parent;
        this.saveButton = this.parent.$$("button").find(exactText("Save"));
        this.cancelButton = this.parent.$$("button").find(exactText("Cancel"));
    }

    @Override
    public void verifyInputFieldDisabled(String title) {
        getInputField(title).verifyIsFieldEditable(false);
    }

    @Override
    public void verifyInputFieldEnabled(String title) {
        getInputField(title).verifyIsFieldEditable(true);
    }

    @Override
    public void verifyTextAreaFieldDisabled(String title) {
        getTextAreaField(title).verifyIsFieldEditable(false);
    }

    @Override
    public void verifyTextAreaFieldEnabled(String title) {
        getTextAreaField(title).verifyIsFieldEditable(true);
    }

    @Override
    public void verifyComboboxFieldDisabled(String title) {
        getComboboxField(title).verifyIsFieldEditable(false);
    }

    @Override
    public void verifyComboboxFieldEnabled(String title) {
        getComboboxField(title).verifyIsFieldEditable(true);
    }

    @Override
    public void verifyCheckboxFieldDisabled(String title) {
        getCheckboxField(title).verifyIsFieldEditable(false);
    }

    @Override
    public void verifyCheckboxIsSelected(String title, boolean isSelected) {
        getCheckboxField(title).verifyIsCheckboxSelected(isSelected);
    }

    @Override
    public void clickCheckbox(String title) {
        getCheckboxField(title).selectCheckbox();
    }

    @Override
    public void verifyIsCheckboxExist(String title, boolean isExist) {
        getCheckboxField(title).isCheckboxExist(isExist);
    }

    @Override
    public void verifyIsCheckboxEnabled(String title, boolean isEnabled) {
        getCheckboxField(title).isCheckboxEnabled(isEnabled);
    }

    @Override
    public void verifyCheckboxFieldEnabled(String title) {
        getCheckboxField(title).verifyIsFieldEditable(true);
    }

    @Override
    public void verifyTextAreaFieldNotVisible(String title) {
        getTextAreaField(title).verifyIsFieldVisible(false);
    }

    @Override
    public void verifyComboboxFieldNotVisible(String title) {
        getComboboxField(title).verifyIsFieldVisible(false);
    }

    @Override
    public void verifyInputFieldNotVisible(String title) {
        getInputField(title).verifyIsFieldVisible(false);
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveButton.click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    private LightningInput getInputField(String title) {
        return new LightningInput(parent, title);
    }

    private LightingCheckbox getCheckboxField(String title) {
        return new LightingCheckbox(parent, title);
    }

    private LightingCombobox getComboboxField(String title) {
        return new LightingCombobox(parent, title);
    }

    private LightningTextArea getTextAreaField(String title) {
        return new LightningTextArea(parent, title);
    }
}