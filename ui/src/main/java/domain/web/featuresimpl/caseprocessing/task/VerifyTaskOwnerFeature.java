package domain.web.featuresimpl.caseprocessing.task;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyTaskOwnerFeature implements Feature {


    private final String taskName;
    private final String expectedOwner;

    public VerifyTaskOwnerFeature(String taskName, String expectedOwner) {
        this.taskName = taskName;
        this.expectedOwner = expectedOwner;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getActivityPublisherComponent()
                .verifyTaskDescriptionContainsText(taskName, expectedOwner);
    }
}