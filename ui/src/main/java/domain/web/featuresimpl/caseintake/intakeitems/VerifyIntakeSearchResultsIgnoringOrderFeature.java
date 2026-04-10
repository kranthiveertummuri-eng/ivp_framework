package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

public class VerifyIntakeSearchResultsIgnoringOrderFeature extends IntakeRecordBaseFeature implements Feature {

    private final List<String> intakeNumbers;

    public VerifyIntakeSearchResultsIgnoringOrderFeature(List<String> intakeNumbers) {
        this.intakeNumbers = intakeNumbers;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage()
                .verifyIntakesInSearchResultsIgnoringOrder(intakeNumbers);
    }

}
