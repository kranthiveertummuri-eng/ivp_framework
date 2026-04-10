package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.io.File;

import static utils.FileUtil.getFileType;
import static utils.JavaScriptFunction.waitForHTML;

public class UploadUnsupportedFileFeature extends InboxRecordBaseFeature implements Feature {
    private final static String ERROR_MESSAGE = "System doesn't support uploaded file format";
    private final InboxComponentModel model;
    private final File file;
    private IInboxItemRecordPage page;

    public UploadUnsupportedFileFeature(InboxComponentModel model, File file) {
        this.model = model;
        this.file = file;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .clickUploadFile()
                .verifyPopupOpen()
                .upload(file)
                .clickUpload()
                .verifyToasterMessage(ERROR_MESSAGE);
        waitForHTML();
        page.verifyPopupNotDisplayed();
        SDTableFeature tableFeature = new SDTableFeature(getSDModel());
        tableFeature.verifyDocMissingInSDGrid();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(file.getName())
                .storageFileType(getFileType(file.getName()))
                .build();
    }
}
