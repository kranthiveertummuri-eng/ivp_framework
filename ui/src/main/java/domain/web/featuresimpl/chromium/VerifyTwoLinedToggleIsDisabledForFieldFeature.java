package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyTwoLinedToggleIsDisabledForFieldFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final String labelPartOne;
    private final String labelPartTwo;

    public VerifyTwoLinedToggleIsDisabledForFieldFeature(Section section, String recordName, String labelPartOne, String labelPartTwo) {
        this.section = section;
        this.recordName = recordName;
        this.labelPartOne = labelPartOne;
        this.labelPartTwo = labelPartTwo;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseMergePage()
                .verifyTwoLinedToggleIsDisabledForField(section, recordName, labelPartOne, labelPartTwo);
    }
}