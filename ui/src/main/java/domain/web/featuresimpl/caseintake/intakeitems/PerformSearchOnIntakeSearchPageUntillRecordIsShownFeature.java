package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature extends IntakeRecordBaseFeature implements Feature {

    private final String intakeNumber;

    public PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(String intakeNumber) {
        this.intakeNumber = intakeNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage()
                .clickOnSearchButtonUntilIntakeIsPresent(intakeNumber);
    }
}
