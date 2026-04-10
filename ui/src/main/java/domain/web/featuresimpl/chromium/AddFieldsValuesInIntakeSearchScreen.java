package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;

public class AddFieldsValuesInIntakeSearchScreen implements Feature {

    private final Map<String, String> fieldValues;
    private final String section;


    public AddFieldsValuesInIntakeSearchScreen(String section, Map<String, String> fieldValues) {
        this.fieldValues = fieldValues;
        this.section = section;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        fieldValues.forEach((label, value) -> UnifiedPageFactory.getIntakeSearchPage()
                .setValueToInputField(section, label, value));
    }
}
