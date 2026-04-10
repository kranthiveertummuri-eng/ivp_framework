package domain.web.page_objects_unified.overlays;

import java.util.List;

public interface ICustomizeColumnsOverlay {

    ICustomizeColumnsOverlay verifyAvailableValues(final List<String> availableValues);
    ICustomizeColumnsOverlay selectValues(final List<String> values);
    ICustomizeColumnsOverlay selectValue(final String values);
    void clickSave();

    ICustomizeColumnsOverlay moveToAvailable(String value);
}
