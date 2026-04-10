package domain.web.featuresimpl.caseintake.task;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyTaskOwnerCIFeature implements Feature {


    private final String taskName;
    private final String expectedOwner;

    public VerifyTaskOwnerCIFeature(String taskName, String expectedOwner) {
        this.taskName = taskName;
        this.expectedOwner = expectedOwner;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyTaskOwner(taskName, expectedOwner);
    }
}