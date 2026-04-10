package domain.web.featuresimpl.caseintake.queryletter;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyQueryLetterCountInQlWidgetFeature implements Feature {
    private final int queryLetterCount;

    public VerifyQueryLetterCountInQlWidgetFeature(int queryLetterCount) {
        this.queryLetterCount = queryLetterCount;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyRowsCountInQueryLetterWidget(queryLetterCount);
    }
}
