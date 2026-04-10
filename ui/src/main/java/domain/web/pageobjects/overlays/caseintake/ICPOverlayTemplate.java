package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICPOverlayTemplate {

    void verifyInputFieldDisabled(String title);

    void verifyInputFieldEnabled(String title);

    void verifyTextAreaFieldDisabled(String title);

    void verifyTextAreaFieldNotVisible(String title);

    void verifyTextAreaFieldEnabled(String title);

    void verifyComboboxFieldDisabled(String title);

    void verifyComboboxFieldEnabled(String title);

    void verifyCheckboxFieldDisabled(String title);

    void verifyCheckboxFieldEnabled(String title);

    void verifyComboboxFieldNotVisible(String title);

    void verifyInputFieldNotVisible(String title);

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    void verifyCheckboxIsSelected(String title, boolean isSelected);

    void verifyIsCheckboxEnabled(String title, boolean isSelected);

    void verifyIsCheckboxExist(String title, boolean isSelected);

    void clickCheckbox(String title);

}
