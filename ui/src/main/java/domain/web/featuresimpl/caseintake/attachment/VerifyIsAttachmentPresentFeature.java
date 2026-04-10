package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIsAttachmentPresentFeature extends InboxRecordBaseFeature implements Feature {
    String fileName;
    boolean isPresent;

    public VerifyIsAttachmentPresentFeature(String fileName, boolean isPresent) {
        this.fileName = fileName;
        this.isPresent = isPresent;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        if(isPresent){
            UnifiedPageFactory.getCaseDetailsPage().verifyAttachmentPresent(fileName);
        } else{
            UnifiedPageFactory.getCaseDetailsPage().verifyIfAttachmentInGridIsNotPresent(fileName);
        }
    }
}
