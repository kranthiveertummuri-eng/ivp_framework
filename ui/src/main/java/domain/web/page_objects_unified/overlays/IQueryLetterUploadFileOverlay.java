package domain.web.page_objects_unified.overlays;

public interface IQueryLetterUploadFileOverlay {
    IQueryLetterUploadFileOverlay verifyThatUploadFileModalIsDisplayed();

    IQueryLetterOverlay uploadFile(String filePath);

    IQueryLetterOverlay clickUpload();
}
