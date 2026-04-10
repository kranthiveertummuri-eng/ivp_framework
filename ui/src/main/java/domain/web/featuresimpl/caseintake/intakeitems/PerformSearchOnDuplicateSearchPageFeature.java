package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class PerformSearchOnDuplicateSearchPageFeature implements Feature {

    private String toastMessage;

    public PerformSearchOnDuplicateSearchPageFeature(String toastMessage) {
        this.toastMessage = toastMessage;
    }

    public PerformSearchOnDuplicateSearchPageFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(toastMessage)) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .clickOnSearchButtonAndVerifyToastMessage(toastMessage);
        } else {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .clickOnSearchButton();
        }
    }
}