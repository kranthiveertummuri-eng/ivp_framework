package repository.inbox;

import data.enums.caseintake.StorageFileName;
import data.models.*;
import data.models.box.Attachment;
import helpers.DateHelper;
import utils.FileUtil;
import utils.RandomUtil;

import java.util.ArrayList;
import java.util.List;

import static helpers.EnvironmentHelper.ENV;

public class TemplateInboxRecordDataRepo implements IInboxDataRepo {

    @Override
    public InboxItems getGlobalEmailInboxModel() {
        return getDummyInboxModel(ENV.getGlobalBUEmail());
    }

    @Override
    public InboxItems getGlobalAfricaEmailInboxModel() {
        return getDummyInboxModel(ENV.getGlobalAfricaBUEmail());
    }

    @Override
    public InboxItems getGlobalAsiaEmailInboxModel() {
        return getDummyInboxModel(ENV.getGlobalAsiaBUEmail());
    }

    @Override
    public InboxItems getAffiliateEmailInboxModel() {
        return getDummyInboxModel(ENV.getAffiliateITEmail());
    }

    @Override
    public AS2InboxItems getAS2InboxModel() {
        List<AS2InboxRequestModel> intakeItemModels = List.of(AS2InboxRequestModel
                .builder()
                .dateTimeReceived(DateHelper.getCurrentDateTime())
                .storageFolderId("Box_Folder_ID_" + new RandomUtil(0, 9999999).getValue())
                .ownerId("")
                .sourceOfCase(ENV.getR2SourceOfCase())
                .AS2messageId("1234567890")
                .AS2safetyId("1234567890")
                .AS2senderId(ENV.getR2Sender())
                .AS2companyNumber("1234567890")
                .sourceDocuments(List.of(SourceDocumentModel
                        .builder()
                        .storageFileId("Box_ID_" + new RandomUtil(0, 9999999).getValue())
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                        .storageFileType("XML")
                        .build()))
                .build());

        return AS2InboxItems.builder()
                .inboxItems(intakeItemModels)
                .build();
    }

    @Override
    public InboxItems getRealGlobalEmailInboxModel(String boxFolderId, List<Attachment> attachments) {
        return getRealEmailInboxModel(ENV.getGlobalBUEmail(), boxFolderId, attachments);
    }
    @Override
    public InboxItems getRealJpEmailInboxModel(String boxFolderId, List<Attachment> attachments) {
        return getRealEmailInboxModel(ENV.getJpBuEmail(), boxFolderId, attachments);
    }
    @Override
    public InboxItems getRealItAffiliateEmailInboxModel(String boxFolderId, List<Attachment> attachments) {
        return getRealEmailInboxModel(ENV.getAffiliateITEmail(), boxFolderId, attachments);
    }

    @Override
    public InboxItems getRealCAAffiliateEmailInboxModel(String boxFolderId, List<Attachment> attachments) {
        return getRealEmailInboxModel(ENV.getAffiliateCAEmail(), boxFolderId, attachments);
    }

    @Override
    public InboxItems getGlobalEmailInboxModel(String subject) {
        return getDummyInboxModel(ENV.getGlobalBUEmail(), subject);
    }

    private InboxItems getRealEmailInboxModel(String emailToAddress, String boxFolderId, List<Attachment> attachments) {
        List<EmailInboxRequestModel> intakeItemModels = List.of(EmailInboxRequestModel
                .builder()
                .storageFolderId(boxFolderId)
                .sourceDocuments(getSourceDocModels(attachments))
                .build()
                .editOf(getBaseEmailInboxRequestModel(emailToAddress)));

        return InboxItems.builder()
                .inboxItems(intakeItemModels)
                .build();
    }

    private InboxItems getDummyInboxModel(String emailToAddress) {
        List<EmailInboxRequestModel> intakeItemModels = List.of(getBaseEmailInboxRequestModel(emailToAddress));
        return InboxItems.builder()
                .inboxItems(intakeItemModels)
                .build();
    }

    private InboxItems getDummyInboxModel(String emailToAddress, String subject) {
        List<EmailInboxRequestModel> intakeItemModels = List.of(EmailInboxRequestModel.builder()
                .emailSubject(subject)
                .build()
                .editOf(getBaseEmailInboxRequestModel(emailToAddress))
        );
        return InboxItems.builder()
                .inboxItems(intakeItemModels)
                .build();
    }

    private List<SourceDocumentModel> getSourceDocModels(List<Attachment> attachments) {
        List<SourceDocumentModel> sourceDocModels = new ArrayList<>();
        attachments.forEach(attachment -> {
            SourceDocumentModel sourceDocModel = SourceDocumentModel
                    .builder()
                    .storageFileId(attachment.getBoxResponse().getEntries().get(0).getId())
                    .storageFileName(attachment.getAttachmentName())
                    .storageFileType(getStorageFileType(FileUtil.getFileType(attachment.getAttachmentName())))
                    .build();
            sourceDocModels.add(sourceDocModel);
        });
        return sourceDocModels;
    }

    private String getStorageFileType(String originalFileType) {
        if (originalFileType.equalsIgnoreCase("JPG") || originalFileType.equalsIgnoreCase("PNG")) {
            return "IMAGE";
        } else {
            return originalFileType;
        }
    }

    private EmailInboxRequestModel getBaseEmailInboxRequestModel(String emailToAddress) {
        return EmailInboxRequestModel
                .builder()
                .dateTimeReceived(DateHelper.getCurrentDateTime())
                .storageFolderId("Box_Folder_ID_" + new RandomUtil(0, 9999999).getValue())
                .emailFromAddress("automation@customertimes.com")
                .emailToAddress(emailToAddress)
                .sourceOfCase("automation@customertimes.com")
                .emailSubject("Automation")
                .emailHasAttachment(true)
                .emailHasBody(true)
                .emailHasSubject(true)
                .sourceDocuments(List.of(getBaseCIOMS(),
                        SourceDocumentModel
                                .builder()
                                .storageFileName(StorageFileName.DUMMY_CIOMS1.getName())
                                .build()
                                .editOf(getBaseCIOMS())))
                .build();
    }

    private SourceDocumentModel getBaseCIOMS() {
        return SourceDocumentModel
                .builder()
                .storageFileId("Box_ID_" + new RandomUtil(0, 9999999).getValue())
                .storageFileName(StorageFileName.DUMMY_CIOMS.getName())
                .storageFileType("PDF")
                .build();
    }
}