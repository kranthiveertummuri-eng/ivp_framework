package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class AddEventAndSaveFeature implements Feature {

    private final String eventAsReported;

    public AddEventAndSaveFeature(String eventAsReported) {
        this.eventAsReported = eventAsReported;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .addEventAndSave(eventAsReported);
    }
}
