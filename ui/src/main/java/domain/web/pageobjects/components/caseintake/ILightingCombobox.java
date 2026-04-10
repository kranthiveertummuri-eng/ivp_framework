package domain.web.pageobjects.components.caseintake;

import java.util.List;

public interface ILightingCombobox<T> {
    void verifyIsFieldEditable(Boolean state);

    void verifyIsFieldVisible(Boolean state);

    LightingCombobox selectItem(String item);

    ILightingCombobox<T> verifySelectedItem(String item);

    ILightingCombobox<T> verifyItemsExist(List<String> comboboxItems);

    ILightingCombobox<T> verifyComboboxRedBorder();

}
