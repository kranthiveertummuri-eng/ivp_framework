package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import org.apache.commons.lang3.RandomStringUtils;

@Log
public class MarkItemAsInvalidAndSaveChangesFeature implements Feature {
    private final InvalidJustificationSnowflake invalidReason;
    private String invalidComment;

    public MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake invalidReason) {
        this.invalidReason = invalidReason;
    }

    public MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake invalidReason, String invalidComment) {
        this.invalidReason = invalidReason;
        this.invalidComment = invalidComment;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMarkAsInvalid()
                .selectReason(invalidReason.getLabelLocalized())
                .save();
        if (invalidReason.equals(InvalidJustificationSnowflake.OTHER)) {
            CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                    .fillInInvalidReasonComment(invalidComment == null ? RandomStringUtils.randomAlphabetic(10) : invalidComment)
                    .save();
        }
    }
}
