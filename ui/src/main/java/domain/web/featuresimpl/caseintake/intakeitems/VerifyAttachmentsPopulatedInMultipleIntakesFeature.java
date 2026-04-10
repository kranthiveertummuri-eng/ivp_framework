package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class VerifyAttachmentsPopulatedInMultipleIntakesFeature implements Feature {

    private final List<String> intakes;
    private final Map<String, Integer> fileNameAndCount;

    public VerifyAttachmentsPopulatedInMultipleIntakesFeature(Map<String, Integer> fileNameAndCount, List<String> intakes) {
        this.fileNameAndCount = fileNameAndCount;
        this.intakes = intakes;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        List<String> attachments = new ArrayList<>();
        intakes.forEach((intake) -> {
            new NavigateToIntake_Impl(intake).execute();
            attachments.addAll(UnifiedPageFactory.getCaseDetailsPage().getAttachmentsNames());
        });
        for (Map.Entry<String, Integer> entry : fileNameAndCount.entrySet()) {
            Assert.assertEquals(Collections.frequency(attachments, entry.getKey()), entry.getValue());
        }
    }
}
