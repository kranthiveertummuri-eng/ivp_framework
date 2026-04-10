package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOnIncludeArchiveRecordsCheckboxAndVerify implements Feature {


    public ClickOnIncludeArchiveRecordsCheckboxAndVerify() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage()
                .checkIncludeArchiveRecordsCheckbox().verifyIncludeArchiveRecordsCheckboxIsChecked();
    }
}
