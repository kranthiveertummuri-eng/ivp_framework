package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class VerifyIntakeStatusOptionsAndSelectInIntakeSearchScreen implements Feature {

    private final String status;
    private final String fieldname;

    public VerifyIntakeStatusOptionsAndSelectInIntakeSearchScreen(String fieldname, String status) {
        this.fieldname = fieldname;
        this.status = status;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage()
                .verifyThatDropdownContainsOptionAndSelect(fieldname, status);
    }
}
