package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOnSimpleSearchCheckboxAndClearAllButton implements Feature {

    public ClickOnSimpleSearchCheckboxAndClearAllButton() {
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage().checkSimpleSearchCheckbox()
                .clickOnClearAllButton();
    }
}
