package repository.box;

import data.enums.caseintake.StorageFileName;
import data.models.box.IConfigHandler;
import io.restassured.response.Response;
import okhttp3.MultipartBody;

import java.io.File;

public interface IBoxDataRepo {

    Response getDeltaJsonFile(String delta_json_id);

    MultipartBody.Part getUsGlobalEmailFolderCreateConfig();

    MultipartBody.Part getJpGlobalEmailFolderCreateConfig();

    MultipartBody.Part getItAffiliateEmailFolderCreateConfig();

    MultipartBody.Part getEmailAttachmentUploadConfig(String parenFolderId);

    MultipartBody.Part getE2bR2FileUploadConfig();

    MultipartBody.Part getE2bR3FileUploadConfig();

    MultipartBody.Part getE2bR2PlusFileUploadConfig();

    File getIntakeStatusUpdatedFile(IConfigHandler model);

    MultipartBody.Part getE2bEmaFileUploadConfig();

    MultipartBody.Part getE2bPviFileUploadConfig();

    MultipartBody.Part getCIOMSAttachment();

    MultipartBody.Part getTakedaAttachment();

    MultipartBody.Part getR2Attachment();

    MultipartBody.Part getImageAttachment();

    MultipartBody.Part getR3Attachment();
    MultipartBody.Part getR3Attachment(String e2bR3FileName);
    MultipartBody.Part getR3AttachmentWithUniqueProduct(int indexOfICSR, String e2bR3FileName);
    MultipartBody.Part getR3EUTriageAttachmentWithUniqueProduct(int indexOfICSR, String e2bR3FileName);
    MultipartBody.Part getR3AttachmentWithUniqueProducts(String e2bR3FileName);
    MultipartBody.Part getR2PlusAttachment();

    MultipartBody.Part getEmaAttachment();

    MultipartBody.Part getPviAttachment();

    MultipartBody.Part getR2Attachment(StorageFileName fileName);

    MultipartBody.Part getUnsupportedAttachment();

    MultipartBody.Part getEmailAttachmentFile(StorageFileName filename, String mediaType);

    MultipartBody.Part getCAAffiliateEmailFolderCreateConfig();

    MultipartBody.Part getR3EMAAttachment();

    MultipartBody.Part getR2EMAAttachment();

    MultipartBody.Part getBoxDownloadConfig(String fileId);

    MultipartBody.Part getDuplicateAttachment(File file);
    MultipartBody.Part getR3Attachment(StorageFileName fileName);
    MultipartBody.Part getR2EMAAttachment(StorageFileName fileName);
    MultipartBody.Part getPviAttachment(StorageFileName fileName);
    MultipartBody.Part getPlusAttachment(StorageFileName fileName);

    MultipartBody.Part getE2bR2NewFileUploadConfig();

    MultipartBody.Part getE2bR3NewFileUploadConfig();

    MultipartBody.Part getE2bR2PlusNewFileUploadConfig();

    MultipartBody.Part getE2bEmaNewFileUploadConfig();

    MultipartBody.Part getE2bPviNewFileUploadConfig();

    MultipartBody.Part getR2NewAttachment();

    MultipartBody.Part getR2NewAttachment(StorageFileName storageFileName);

    MultipartBody.Part getR2PlusNewAttachment();

    MultipartBody.Part getR2PlusNewAttachment(StorageFileName storageFileName);

    MultipartBody.Part getEmaNewAttachment();

    MultipartBody.Part getPviNewAttachment();

    MultipartBody.Part getPviNewAttachment(File file);

    MultipartBody.Part getPviNewAttachment(StorageFileName storageFileName);

    MultipartBody.Part getR2EMANewAttachment(StorageFileName fileName);

    MultipartBody.Part getR3NewAttachment(StorageFileName fileName);

    MultipartBody.Part getR3NewAttachment(File file);
    MultipartBody.Part getR2NewAttachment(File file);
    MultipartBody.Part getR2EMANewAttachment(File fileName);
    MultipartBody.Part getR2PlusNewAttachment(File file);

    MultipartBody.Part getEmailAttachment(File file, String mediaType);
    MultipartBody.Part getHaSwissMedicAttachment(String fileName);
    MultipartBody.Part getHaSwissMedicFileUploadConfig();
    MultipartBody.Part getBpCanadaAttachment(String fileName);
    MultipartBody.Part getBpCanadaFileUploadConfig();
    MultipartBody.Part getBpMHRAAttachment(String fileName);
    MultipartBody.Part getBpMHRAFileUploadConfig();
    MultipartBody.Part getEMDRFileUploadConfig();
    MultipartBody.Part getPMDAFileUploadConfig();
    MultipartBody.Part getEMDRAttachment(String filename);
    MultipartBody.Part getPMDAttachment(String filename);
    MultipartBody.Part getPMDAttachment(File file);
    MultipartBody.Part getEMDRAttachment(File file);
    MultipartBody.Part getEuTriageFileUploadConfig();
    MultipartBody.Part getEuTriageAttachment(String fileName);
}
