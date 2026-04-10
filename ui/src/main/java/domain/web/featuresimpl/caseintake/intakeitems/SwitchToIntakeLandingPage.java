package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import utils.SeleniumUtils;
import utils.TestContext;

public class SwitchToIntakeLandingPage implements Feature {

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        SeleniumUtils.switchToActiveSubtab(TestContext.getIntakeNumber());
    }
}