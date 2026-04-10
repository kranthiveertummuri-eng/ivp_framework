package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.io.File;
import java.util.List;

public class VerifyUploadFileCancelFeature extends InboxRecordBaseFeature implements Feature {
    private final List<File> files;
    boolean isClickOnCancelThisButton;
    private IInboxItemRecordPage page;

    public VerifyUploadFileCancelFeature(boolean isClickOnCancelThisButton, List<File> files) {
        this.isClickOnCancelThisButton = isClickOnCancelThisButton;
        this.files = files;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        files.forEach(file -> {
            page.getSourceDocumentsComponent()
                    .clickUploadFile()
                    .verifyPopupOpen()
                    .verifyUploadButtonEnabled(false)
                    .upload(file)
                    .verifyIsFileDisplayed(file.getName(), true);
            if(isClickOnCancelThisButton){
                CaseIntakePageFactory.getUploadOverlay().clickOnCancelThisUploadButton();
            }else{
                CaseIntakePageFactory.getUploadOverlay().clickOnCancelButton();
            }
            CaseIntakePageFactory.getUploadOverlay()
                    .verifyIsFileDisplayed(file.getName(), false)
                    .clickOnCloseButton();
            page.getSourceDocumentsComponent().VerifyIsDocumentPresent(file.getName(), false);
        });
    }
}
