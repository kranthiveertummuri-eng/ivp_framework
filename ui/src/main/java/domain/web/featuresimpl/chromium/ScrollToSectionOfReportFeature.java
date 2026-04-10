package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

public class ScrollToSectionOfReportFeature implements Feature {

    private final List<String> sections;

    public ScrollToSectionOfReportFeature(List<String> sections) {
        this.sections = sections;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .switchToFrameAndScrollViaSections(sections.toArray(new String[0]));
    }
}