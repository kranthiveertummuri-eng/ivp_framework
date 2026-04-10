package repository.box;

import com.fasterxml.jackson.databind.ObjectMapper;
import component.ApiServices;
import data.SystemProperties;
import data.enums.caseintake.StorageFileName;
import data.models.box.*;
import helpers.DateHelper;
import helpers.Environment;
import io.restassured.response.Response;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.aeonbits.owner.ConfigFactory;
import org.apache.commons.lang3.RandomStringUtils;
import utils.FileUtil;
import utils.RandomUtil;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import static data.SystemProperties.PTE_CODE;
import static data.enums.caseintake.StorageFileName.*;
import static helpers.EnvironmentHelper.ENV;
import static utils.E2bFormUtil.*;

public class TemplateBoxDataRepo implements IBoxDataRepo {

    static String URI = SystemProperties.getValue("box_folder_url");
    static String USER_ID = SystemProperties.getValue("box_userid");
    static String AUTH_TOKEN = SystemProperties.getValue("box_auth_token");
    ApiServices api = new ApiServices();
    private final Environment env = ConfigFactory.create(Environment.class);
    private static final List<String> NEW_API_RELEASES = Arrays.asList("V6", "V7", "V8", "V9");

    @Override
    public Response getDeltaJsonFile(String delta_json_id) {
        HashMap<String, String> headersMap = TemplateBoxDataRepo.headers();
        return api.postServiceWithMultipartSingleAttachment(URI, headersMap, getBoxDownloadConfigFile(delta_json_id));
    }

    public static HashMap<String, String> headers() {
        HashMap<String, String> headersMap = new HashMap<String, String>();
        headersMap.put("X-Ivp-Tid", "test-" + RandomStringUtils.randomNumeric(5, 5));
        headersMap.put("X-Ivp-Pte-Code", PTE_CODE);
        headersMap.put("X-Ivp-User-Lang", "en_US");
        headersMap.put("X-Ivp-User-Id", USER_ID);
        headersMap.put("Authorization", AUTH_TOKEN);
        headersMap.put("X-Ivp-User-Lang", "application/json");
        headersMap.put("Content-Type", "multipart/form-data");

        return headersMap;
    }

    @Override
    public MultipartBody.Part getUsGlobalEmailFolderCreateConfig() {
        return getHandlerConfigAttachment(getFolderCreateConfigModel(env.getUsGlobalEmailBoxPath()));
    }
    @Override
    public MultipartBody.Part getJpGlobalEmailFolderCreateConfig() {
        return getHandlerConfigAttachment(getFolderCreateConfigModel(env.getJpGlobalEmailBoxPath()));
    }

    @Override
    public MultipartBody.Part getItAffiliateEmailFolderCreateConfig() {
        return getHandlerConfigAttachment(getFolderCreateConfigModel(env.getItAffiliateEmailBoxPath()));
    }

    @Override
    public MultipartBody.Part getCAAffiliateEmailFolderCreateConfig() {
        return getHandlerConfigAttachment(getFolderCreateConfigModel(env.getCAAffiliateEmailBoxPath()));
    }

    @Override
    public MultipartBody.Part getEmailAttachmentUploadConfig(String parenFolderId) {
        return getHandlerConfigAttachment(getFileUploadConfigModel(parenFolderId));
    }

    @Override
    public MultipartBody.Part getE2bR2FileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR2BoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bR2NewFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR2FDANewBoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bR3FileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR3BoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bR3NewFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR3EMANewBoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bR2PlusFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR2PlusBoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bR2PlusNewFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR2PlusNewBoxPath()));
    }
    @Override
    public File getIntakeStatusUpdatedFile(IConfigHandler model) {
        return getIntakeStatusUpdateAttachment(model);
    }

    @Override
    public MultipartBody.Part getE2bEmaFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bEmaBoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bEmaNewFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bR2EmaNewBoxPath()));
    }

    @Override
    public MultipartBody.Part getHaSwissMedicFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getHaSwissMedicBoxPath()));
    }

    @Override
    public MultipartBody.Part getBpCanadaFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getBpCandaBoxPath()));
    }

    @Override
    public MultipartBody.Part getBpMHRAFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getBpMhraBoxPath()));
    }

    @Override
    public MultipartBody.Part getE2bPviFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bPviBoxPath()));
    }

    @Override
    public MultipartBody.Part getEMDRFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2BEMDRBoxPath()));
    }

    @Override
    public MultipartBody.Part getPMDAFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2b_r3_pmda_box_path()));
    }

    @Override
    public MultipartBody.Part getEMDRAttachment(String filename) {
        File file = getUniqueEMDRForm(filename);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPMDAttachment(String filename) {
        File file = getUniqueE2bR3PMDAForm(filename);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPMDAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getEMDRAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getE2bPviNewFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getE2bPviNewBoxPath()));
    }

    @Override
    public MultipartBody.Part getCIOMSAttachment() {
        return getEmailAttachment(CIOMS, "file/pdf");
    }

    @Override
    public MultipartBody.Part getTakedaAttachment() {
        return getEmailAttachment(TAKEDA, "file/pdf");
    }

    @Override
    public MultipartBody.Part getUnsupportedAttachment() {
        return getDifferentExtensionAttachment(LOG_FILE, "file/log");
    }

    @Override
    public MultipartBody.Part getEmailAttachmentFile(StorageFileName filename, String mediaType) {
        return getEmailAttachment(filename, mediaType);
    }

    public MultipartBody.Part getImageAttachment() {
        return getDifferentExtensionAttachment(JPEG_SAMPLE, "file/jpeg");
    }

    @Override
    public MultipartBody.Part getR2Attachment() {
        File file = getUniqueE2bR2Form();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2Attachment(StorageFileName fileName) {
        File file = getUniqueE2bR2Form(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getDuplicateAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3Attachment() {
        File file = getUniqueE2bR3Form();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3Attachment(String e2bR3FileName) {
        File file = getUniqueE2bR3Form(e2bR3FileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3AttachmentWithUniqueProduct(int indexOfICSR, String e2bR3FileName) {
        File file = getUniqueE2bR3FormWithUniqueProduct(indexOfICSR, e2bR3FileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }
    @Override
    public MultipartBody.Part getR3EUTriageAttachmentWithUniqueProduct(int indexOfICSR, String e2bR3FileName) {
        File file = getUniqueE2bR3EUTriageFormWithUniqueProduct(indexOfICSR, e2bR3FileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3AttachmentWithUniqueProducts(String e2bR3FileName) {
        File file = getUniqueE2bR3FormWithUniqueProducts(e2bR3FileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2PlusAttachment() {
        File file = getUniqueE2bR2PlusForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getEmaAttachment() {
        File file = getUniqueE2bEmaForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPviAttachment() {
        File file = getUniqueE2bPviForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    private MultipartBody.Part getEmailAttachment(StorageFileName fileName, String mediaType) {
        File file = FileUtil.getFileFromEmailAttachmentsByName(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse(mediaType), file));
    }
    private MultipartBody.Part getDifferentExtensionAttachment(StorageFileName fileName, String mediaType) {
        File file = FileUtil.getDifferentExtensionFileByName(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse(mediaType), file));
    }

    @Override
    public MultipartBody.Part getEmailAttachment(File file, String mediaType) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse(mediaType), file));
    }

    @Override
    public MultipartBody.Part getR3EMAAttachment() {
        File file = getUniqueE2bR3EmaForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2EMAAttachment() {
        File file = getUniqueE2bR2EmaForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3Attachment(StorageFileName fileName) {
        File file = getUniqueE2bR3EmaForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2EMAAttachment(StorageFileName fileName) {
        File file = getUniqueE2bR2EmaForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPviAttachment(StorageFileName fileName) {
        File file = getUniqueE2bPviForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPlusAttachment(StorageFileName fileName) {
        File file = getUniqueE2bR2PlusForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    private FileUploadConfigModel getFileUploadConfigModel(String parenFolderId) {
        return FileUploadConfigModel.builder()
                .configType("box")
                .consumerId("BOX_API")
                .boxAppUserId(env.getIvpUserId())
                .targetOperation(true)
                .targetInfo(TargetInfo.builder()
                        .targetName("BOX")
                        .build())
                .operationInfo(OperationInfo.builder()
                        .operationType("FILE-UPLOAD")
                        .parentFolderId(parenFolderId)
                        .description(DateHelper.getCurrentDate())
                        .build())
                .build();
    }

    private FolderCreateConfigModel getFolderCreateConfigModel(String parentFolderId) {
        return FolderCreateConfigModel.builder()
                .configType("box")
                .consumerId("BOX_API")
                .boxAppUserId(env.getIvpUserId())
                .targetOperation(true)
                .targetInfo(TargetInfo.builder()
                        .targetName("BOX")
                        .build())
                .operationInfo(List.of(OperationInfo.builder()
                        .operationType("FOLDER-CREATE")
                        .parentFolderId(parentFolderId)
                        .folderName(RandomUtil.getRandomString())
                        .build()))
                .build();
    }

    private MultipartBody.Part getHandlerConfigAttachment(IConfigHandler model) {
        File file = getIntakeStatusUpdateAttachment(model);
        return MultipartBody.Part.createFormData("handlerConfig", file.getName(), RequestBody.create(MediaType.parse("file"), file));
    }
    private File getIntakeStatusUpdateAttachment(IConfigHandler model) {
        String fileName = RandomUtil.getRandomString();
        File file = new File(String.format("target/%s.json", fileName));
        try {
            new ObjectMapper().writeValue(file, model);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }
    private File getHandlerConfigAttachment(String delta_json_id) {
        String fileName = RandomUtil.getRandomString();

        File file = new File(String.format("target/%s.json", fileName));
        try {
            new ObjectMapper().writeValue(file, getBoxDownloadConfigModel(delta_json_id));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    @Override
    public MultipartBody.Part getBoxDownloadConfig(String fileId) {
        return getHandlerConfigAttachment(getBoxDownloadConfigModel(fileId));
    }
    public File getBoxDownloadConfigFile(String delta_json_id) {
        return getHandlerConfigAttachment(delta_json_id);
    }

    @Override
    public MultipartBody.Part getR2NewAttachment() {
        File file = getUniqueE2bR2NewForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2NewAttachment(StorageFileName storageFileName) {
        File file = getUniqueE2bR2NewForm(storageFileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2PlusNewAttachment() {
        File file = getUniqueE2bR2PlusNewForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2PlusNewAttachment(StorageFileName storageFileName) {
        File file = getUniqueE2bR2PlusNewForm(storageFileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getEmaNewAttachment() {
        File file = getUniqueE2bEmaNewForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPviNewAttachment() {
        File file = getUniqueE2bPviNewForm();
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPviNewAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getPviNewAttachment(StorageFileName storageFileName) {
        File file = getUniqueE2bPviNewForm(storageFileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2EMANewAttachment(StorageFileName fileName) {
        File file = getUniqueE2bR2EmaNewForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getHaSwissMedicAttachment(String fileName) {
        File file = getUniqueE2bHaSwissMedicForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getBpCanadaAttachment(String fileName) {
        File file = getUniqueE2bBpCanadaForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getBpMHRAAttachment(String fileName) {
        File file = getUniqueE2bBpMHRAForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }
    @Override
    public MultipartBody.Part getEuTriageAttachment(String fileName) {
        File file = getUniqueE2bEuTriageForm(fileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3NewAttachment(StorageFileName storageFileName) {
        File file = getUniqueE2bR3NewForm(storageFileName);
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR3NewAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2NewAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2EMANewAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }

    @Override
    public MultipartBody.Part getR2PlusNewAttachment(File file) {
        return MultipartBody.Part.createFormData(getAttachmentKey(), file.getName(), RequestBody.create(MediaType.parse("text/xml"), file));
    }
    @Override
    public MultipartBody.Part getEuTriageFileUploadConfig() {
        return getHandlerConfigAttachment(getFileUploadConfigModel(env.getEuTriageBoxPath()));
    }
    private FileDownloadConfigModel getBoxDownloadConfigModel(String fileId) {
        return FileDownloadConfigModel.builder()
                .configType("box")
                .consumerId("BOX_API")
                .targetOperation(true)
                .targetInfo(TargetInfo.builder()
                        .targetName("BOX")
                        .build())
                .operationInfo(OperationInfo.builder()
                        .operationType("FILE-CONTENT")
                        .fileId(fileId)
                        .downloadType("BODY")
                        .build())
                .build();
    }

    public String getAttachmentKey() {
        if (NEW_API_RELEASES.contains(ENV.getRelease())) {
            return "attachments";
        } else {
            return "attachment_1";
        }
    }
}