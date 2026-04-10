package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyAttachmentIsPresentInTheGrid implements Feature {

    private final boolean isPresent;
    private final String fileName;

    public VerifyAttachmentIsPresentInTheGrid(boolean isPresent, String fileName) {
        this.isPresent = isPresent;
        this.fileName = fileName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        if (isPresent) {
            UnifiedPageFactory.getCaseDetailsPage().verifyAttachmentPresent(fileName);
        } else {
            UnifiedPageFactory.getCaseDetailsPage().verifyAttachmentNotPresent(fileName);
        }
    }
}
