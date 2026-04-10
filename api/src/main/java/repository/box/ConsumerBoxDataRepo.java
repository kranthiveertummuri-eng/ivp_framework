package repository.box;

import box.BoxController;
import box.Ichicsrack;
import box.MCCIIN200101UV01;
import data.models.box.Attachment;
import data.models.box.FileUploadResponseRoot;
import data.models.box.FileUploadResponseRootNew;
import data.models.box.FolderCreateResponse;
import lombok.extern.java.Log;
import okhttp3.MultipartBody;
import repository.RecordRepository;

import java.util.Arrays;
import java.util.List;

import static helpers.EnvironmentHelper.ENV;


@Log
public class ConsumerBoxDataRepo {

    private static final List<String> NEW_API_RELEASES = Arrays.asList("V6", "V7", "V8", "V9");

    public static Attachment uploadEmailAttachment(String parenFolderId, MultipartBody.Part attachment) {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            FileUploadResponseRootNew response = BoxController.uploadFileNew(ENV.getEnv(),
                    RecordRepository.getTemplateBoxRepository()
                            .getEmailAttachmentUploadConfig(parenFolderId), attachment);
            return response.getResponseInfo().get(0);
        }
        else {
            FileUploadResponseRoot response = BoxController.uploadFile(ENV.getEnv(),
                    RecordRepository.getTemplateBoxRepository()
                            .getEmailAttachmentUploadConfig(parenFolderId), attachment);
            return response.getResponseInfo().getAttachment1();
        }
    }

    public static Attachment uploadE2bAttachment(MultipartBody.Part handlerConfig, MultipartBody.Part attachment) {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            FileUploadResponseRootNew response = BoxController.uploadFileNew(ENV.getEnv(),
                    handlerConfig,
                    attachment);
            Attachment responseAttachment = response.getResponseInfo().get(0);
            log.info("File ID: " + responseAttachment.getBoxResponse().getEntries().get(0).getId());
            return responseAttachment;
        } else {
            FileUploadResponseRoot response = BoxController.uploadFile(ENV.getEnv(),
                    handlerConfig,
                    attachment);
            return response.getResponseInfo().getAttachment1();
        }
    }

    public static FolderCreateResponse createUsGlobalEmailFolder() {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            return BoxController.createFolderNew(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getUsGlobalEmailFolderCreateConfig()).get(0);
        } else {
            return BoxController.createFolder(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getUsGlobalEmailFolderCreateConfig()).get(0);
        }
    }
    public static FolderCreateResponse createJPGlobalEmailFolder() {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            return BoxController.createFolderNew(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getJpGlobalEmailFolderCreateConfig()).get(0);
        } else {
            return BoxController.createFolder(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getJpGlobalEmailFolderCreateConfig()).get(0);
        }
    }

    public static FolderCreateResponse createItAffiliateEmailFolder() {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            return BoxController.createFolderNew(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getItAffiliateEmailFolderCreateConfig()).get(0);
        } else {
            return BoxController.createFolder(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getItAffiliateEmailFolderCreateConfig()).get(0);
        }
    }

    public static FolderCreateResponse createCAAffiliateEmailFolder() {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            return BoxController.createFolderNew(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getCAAffiliateEmailFolderCreateConfig()).get(0);
        }
        else{
            return BoxController.createFolder(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getCAAffiliateEmailFolderCreateConfig()).get(0);
        }
    }

    public static Ichicsrack downloadBoxXML(String fileId) {
        return BoxController.downloadFile(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getBoxDownloadConfig(fileId));
    }

    public static MCCIIN200101UV01 downloadBoxXMLForR3(String fileId) {
        return BoxController.downloadFileR3(ENV.getEnv(), RecordRepository.getTemplateBoxRepository().getBoxDownloadConfig(fileId));
    }
}
