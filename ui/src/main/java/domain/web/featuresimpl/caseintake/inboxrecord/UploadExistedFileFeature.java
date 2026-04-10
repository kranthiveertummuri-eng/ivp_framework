package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.io.File;

import static utils.FileUtil.getFileType;

public class UploadExistedFileFeature extends InboxRecordBaseFeature implements Feature {
    private final static String TOASTER_TITLE = "Success!",
            TOASTER_MESSAGE = "File is successfully uploaded!";
    private final InboxComponentModel model;
    private final File file;
    private IInboxItemRecordPage page;

    public UploadExistedFileFeature(InboxComponentModel model, File file) {
        this.model = model;
        this.file = file;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        uploadExistedFile(getReplacedSDModel(), () -> CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay().replace());
        uploadExistedFile(getNewVersionSDModel(), () -> CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay().createNew());
    }

    private void uploadExistedFile(SDDto sdDto, Runnable runnable) {
        page.getSourceDocumentsComponent()
                .clickUploadFile()
                .verifyPopupOpen()
                .upload(file)
                .clickUpload();
        CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay()
//                .verifyWarningDisplayed(true)
                .verifyCreateNewBtnDisplayed(true)
                .verifyReplaceBtnDisplayed(true);
        runnable.run();
        SDTableFeature tableFeature = new SDTableFeature(sdDto);
        page.verifyToasterTitle(TOASTER_TITLE);
        page.verifyToasterMessage(TOASTER_MESSAGE);
        page.verifyPopupNotDisplayed();
        tableFeature.verifySDDetails();
    }

    private SDDto getReplacedSDModel() {
        return SDDto.builder()
                .fileName(file.getName())
                .storageFileType(getFileType(file.getName()))
                .documentStatus("Not Started")
                .build();
    }

    private SDDto getNewVersionSDModel() {
        String partialFileName = file.getName().substring(0, file.getName().indexOf("."));
        String fileType = getFileType(file.getName());
        return SDDto.builder()
                .fileName(String.format("%s_v2.%s", partialFileName, fileType.toLowerCase()))
                .storageFileType(fileType)
                .documentStatus("Not Started")
                .build();
    }
}
