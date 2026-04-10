package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class WaitUntilIntakesAppearInSnowflakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final List<String> intakeNumbers;

    public WaitUntilIntakesAppearInSnowflakeFeature(List<String> intakeNumbers) {
        this.intakeNumbers = intakeNumbers;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        for (String intakeNumber : intakeNumbers) {
            UnifiedPageFactory.getIntakeSearchPage()
                    .waitUntilIntakeAddedToSnowflakeDB(intakeNumber);
        }
    }
}
