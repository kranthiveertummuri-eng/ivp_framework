package repository.inbox;

import compute.ComputeAPI;
import data.enums.caseintake.StorageFileName;
import data.models.CreateSalesforceResponseModel;
import data.models.InboxModel;
import data.models.box.Attachment;
import data.models.sfobjects.RecordModel;
import lombok.SneakyThrows;
import lombok.extern.java.Log;
import org.hamcrest.Matchers;
import repository.RecordRepository;
import repository.box.ConsumerBoxDataRepo;
import salesforce.SalesforceController;
import util.JsonUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static helpers.EnvironmentHelper.ENV;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;
import static repository.RecordRepository.getTemplateBoxRepository;
import static repository.box.ConsumerBoxDataRepo.uploadE2bAttachment;
import static salesforce.SalesforceController.*;

@Log
public class ConsumerInboxRecordDataRepo {

    private final static String NAMESPACE_CI = ENV.getCINameSpace();

    public InboxModel getGlobalEmailInbox() {
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getGlobalEmailInboxModel());
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getGlobalEmailInbox(String subject) {
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getGlobalEmailInboxModel(subject));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getGlobalAfricaEmailInbox() {
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getGlobalAfricaEmailInboxModel());
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getGlobalAsiaEmailInbox() {
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getGlobalAsiaEmailInboxModel());
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getAffiliateEmailInbox() {
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getAffiliateEmailInboxModel());
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getAS2InboxModel() {
        CreateSalesforceResponseModel createSalesforceResponseModel = createAS2InboxItem(RecordRepository.getTemplateInboxRepository().getAS2InboxModel());
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealGlobalEmailInbox() {
        String folderId = ConsumerBoxDataRepo.createUsGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealGlobalEmailInboxModel(folderId, getEmailAttachments(folderId)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealGlobalEmailInbox(Map<File, String> attachments) {
        String folderId = ConsumerBoxDataRepo.createUsGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealGlobalEmailInboxModel(folderId, getEmailAttachments(folderId, attachments)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }
    public InboxModel getRealJpEmailInbox(Map<File, String> attachments) {
        String folderId = ConsumerBoxDataRepo.createJPGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createJpEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealJpEmailInboxModel(folderId, getEmailAttachments(folderId, attachments)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealGlobalEmailInbox(StorageFileName storageFileName, String fileType) {
        String folderId = ConsumerBoxDataRepo.createUsGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealGlobalEmailInboxModel(folderId, getEmailWithAttachment(folderId, storageFileName, fileType)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealGlobalEmailInboxTakedaAttachments() {
        String folderId = ConsumerBoxDataRepo.createUsGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealGlobalEmailInboxModel(folderId, getEmailTakedaAttachment(folderId)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealGlobalEmailInboxUnsupportedAttachments() {
        String folderId = ConsumerBoxDataRepo.createUsGlobalEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealGlobalEmailInboxModel(folderId, getEmailUnsupportedAttachment(folderId)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealItAffiliateEmailInbox() {
        String folderId = ConsumerBoxDataRepo.createItAffiliateEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealItAffiliateEmailInboxModel(folderId, getEmailAttachments(folderId)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public InboxModel getRealCAAffiliateEmailInbox() {
        String folderId = ConsumerBoxDataRepo.createCAAffiliateEmailFolder().getFolderCreate().getId();
        CreateSalesforceResponseModel createSalesforceResponseModel = createEmailInboxItem(RecordRepository.getTemplateInboxRepository().getRealCAAffiliateEmailInboxModel(folderId, getEmailAttachments(folderId)));
        return new JsonUtil(createSalesforceResponseModel).getInboxItems().getCreatedRecords().getInboxes().get(0);
    }

    public RecordModel getAS2R2Inbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2FileUploadConfig(), getTemplateBoxRepository().getR2Attachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2Inbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2FileUploadConfig(), getTemplateBoxRepository().getR2Attachment(file))
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3Inbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3Attachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3Inbox(String e2bR3fileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3Attachment(e2bR3fileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3InboxWithUniqueProduct(int indexOfICSR, String e2bR3fileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3AttachmentWithUniqueProduct(indexOfICSR, e2bR3fileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R3EUTriageInboxWithUniqueProduct(int indexOfICSR, String e2bR3fileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getEuTriageFileUploadConfig(), getTemplateBoxRepository().getR3EUTriageAttachmentWithUniqueProduct(indexOfICSR, e2bR3fileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3InboxWithUniqueProducts(String e2bR3fileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3AttachmentWithUniqueProducts(e2bR3fileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2PlusInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusFileUploadConfig(), getTemplateBoxRepository().getR2PlusAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2EmaInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaFileUploadConfig(), getTemplateBoxRepository().getEmaAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2PviInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bPviFileUploadConfig(), getTemplateBoxRepository().getPviAttachment())
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3EMAInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3EMAAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2EMAInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaFileUploadConfig(), getTemplateBoxRepository().getR2EMAAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2NewInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2NewFileUploadConfig(), getTemplateBoxRepository().getR2NewAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2NewInbox(StorageFileName storageFileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2NewFileUploadConfig(), getTemplateBoxRepository().getR2NewAttachment(storageFileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2PlusNewInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusNewFileUploadConfig(), getTemplateBoxRepository().getR2PlusNewAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2PlusNewInbox(StorageFileName storageFileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusNewFileUploadConfig(), getTemplateBoxRepository().getR2PlusNewAttachment(storageFileName))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2EmaNewInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaNewFileUploadConfig(), getTemplateBoxRepository().getEmaNewAttachment())
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2PviNewInbox() {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bPviNewFileUploadConfig(), getTemplateBoxRepository().getPviNewAttachment())
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2PviNewInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bPviNewFileUploadConfig(), getTemplateBoxRepository().getPviNewAttachment(file))
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2PviNewInbox(StorageFileName storageFileName) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bPviNewFileUploadConfig(), getTemplateBoxRepository().getPviNewAttachment(storageFileName))
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    @SneakyThrows
    private RecordModel getInboxBySourceDocName(String documentName) {
        RecordModel inbox = await().atMost(180, SECONDS)
                .ignoreExceptions()
                .pollInterval(15, SECONDS)
                .until(() -> findInboxBySourceDocName(documentName), Matchers.not(Matchers.empty()))
                        .get(0);
        log.info(inbox.toString());
        return inbox;
    }

    private List<RecordModel> findInboxBySourceDocName(String sourceDocName) {
        String query = String.format("SELECT+%s__Inbox__c,%s__Inbox__r.Name,%s__Storage_File_Name__c+FROM+%s__Source_Document__c+WHERE+%s__Storage_File_Name__c", NAMESPACE_CI, NAMESPACE_CI, NAMESPACE_CI, NAMESPACE_CI, NAMESPACE_CI)+"+LIKE+'"+ sourceDocName +"'";
        return SalesforceController.executeQuery(query).getRecords();
    }

    private List<Attachment> getEmailAttachments(String parentFolderId) {
        return List.of(ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getCIOMSAttachment()),
                ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getTakedaAttachment()),
                ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getImageAttachment())
        );
    }

    private List<Attachment> getEmailAttachments(String parentFolderId, Map<File, String> fileAttachments) {
        List<Attachment> mailAttachments = new ArrayList<>();
        for (Map.Entry<File, String> entry: fileAttachments.entrySet()) {
            mailAttachments.add(
                    ConsumerBoxDataRepo.uploadEmailAttachment(
                            parentFolderId,
                            RecordRepository.getTemplateBoxRepository().getEmailAttachment(entry.getKey(), entry.getValue())
                    )
            );
        }
        return mailAttachments;
    }

    private List<Attachment> getEmailTakedaAttachment(String parentFolderId) {
        return List.of(ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getTakedaAttachment()));
    }

    private List<Attachment> getEmailUnsupportedAttachment(String parentFolderId) {
        return List.of(ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getUnsupportedAttachment()));
    }

    private List<Attachment> getEmailWithAttachment(String parentFolderId, StorageFileName storageFileName, String mediaType) {
        return List.of(ConsumerBoxDataRepo.uploadEmailAttachment(parentFolderId, RecordRepository.getTemplateBoxRepository().getEmailAttachmentFile(storageFileName, mediaType)));
    }

    private String getE2BSalesForceFileName(String originalFileName) {
        return originalFileName.substring(0, originalFileName.indexOf(".")) + "_utf8.xml";
    }
    private String getE2BSalesForceLatestFileName(String originalFileName) {
        return originalFileName.substring(0, originalFileName.indexOf(".")) + "%25"+ ".xml";
    }

    public RecordModel getAS2R2PlusInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusFileUploadConfig(), getTemplateBoxRepository().getDuplicateAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3EMADuplicateInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getDuplicateAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R3EMAEUTriageDuplicateInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getEuTriageFileUploadConfig(), getTemplateBoxRepository().getDuplicateAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R3EMAInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3FileUploadConfig(), getTemplateBoxRepository().getR3Attachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R3EMANewInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3NewFileUploadConfig(), getTemplateBoxRepository().getR3NewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R3EMANewInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR3NewFileUploadConfig(), getTemplateBoxRepository().getR3NewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R2EMAInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaFileUploadConfig(), getTemplateBoxRepository().getR2EMAAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2R2EMANewInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaNewFileUploadConfig(), getTemplateBoxRepository().getR2EMANewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2HaSwissMedicInbox(String file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getHaSwissMedicFileUploadConfig(), getTemplateBoxRepository().getHaSwissMedicAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2EuTriageInbox(String file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getEuTriageFileUploadConfig(), getTemplateBoxRepository().getEuTriageAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2BpCanadaInbox(String file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getBpCanadaFileUploadConfig(), getTemplateBoxRepository().getBpCanadaAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2BpMHRAInbox(String file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getBpMHRAFileUploadConfig(), getTemplateBoxRepository().getBpMHRAAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getAS2PviInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bPviFileUploadConfig(), getTemplateBoxRepository().getPviAttachment(file))
                .getAttachmentName();
        log.info("Uploaded file name: " + fileName);
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R2PlusInbox(StorageFileName file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusFileUploadConfig(), getTemplateBoxRepository().getPlusAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R2FDANewInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2NewFileUploadConfig(), getTemplateBoxRepository().getR2NewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R2EMANewInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bEmaNewFileUploadConfig(), getTemplateBoxRepository().getR2EMANewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getAS2R2PlusNewInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getE2bR2PlusNewFileUploadConfig(), getTemplateBoxRepository().getR2PlusNewAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getEMDRInbox(String filename) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getEMDRFileUploadConfig(), getTemplateBoxRepository().getEMDRAttachment(filename))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getPMDAInbox(String filename) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getPMDAFileUploadConfig(), getTemplateBoxRepository().getPMDAttachment(filename))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getPMDAInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getPMDAFileUploadConfig(), getTemplateBoxRepository().getPMDAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }

    public RecordModel getEMDRInbox(File file) {
        String fileName = uploadE2bAttachment(getTemplateBoxRepository().getEMDRFileUploadConfig(), getTemplateBoxRepository().getEMDRAttachment(file))
                .getAttachmentName();
        return getInboxBySourceDocName(getE2BSalesForceFileName(fileName));
    }
    public RecordModel getInboxDetails(File file) {
        new ComputeAPI().createInbox(file);
        return getInboxBySourceDocName(getE2BSalesForceLatestFileName(file.getName()));
    }
}