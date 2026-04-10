package domain.web.pageobjects.components.caseintake;

public interface ILightingCheckbox {

    void verifyIsFieldEditable(Boolean state);

    void verifyIsCheckboxSelected(boolean state);

    void selectCheckbox();

    void isCheckboxEnabled(boolean isEnabled);

    void isCheckboxExist(boolean isEnabled);
}
