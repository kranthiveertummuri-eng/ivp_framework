package data.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SourceDocumentModel implements EditableModel<SourceDocumentModel> {
    private String storageFileName;
    private String storageFileId;
    private String storageFileType;
    private boolean isEmailMessage;
    private String documentExtractionStatus;
    private String documentExtractionCanonicalFileId;
    private Integer documentExtractionGroup;
    private String E2BinitialFollowup;
    private String E2BcaseNumber;
    private String E2BnullificationAmendment;
    private String E2BpreviewFileId;
    private String E2BvalidationFileId;
    private String documentExtractionStatusDescription;
    private String id;
    private String name;

    @Override
    public SourceDocumentModel editOf(SourceDocumentModel model) {
        SourceDocumentModel.SourceDocumentModelBuilder builder = SourceDocumentModel.builder();
        builder.storageFileName(storageFileName == null ? model.getStorageFileName() : storageFileName);
        builder.storageFileId(storageFileId == null ? model.getStorageFileId() : storageFileId);
        builder.storageFileType(storageFileType == null ? model.getStorageFileType() : storageFileType);
        builder.documentExtractionStatus(documentExtractionStatus == null ? model.getDocumentExtractionStatus() : documentExtractionStatus);
        builder.documentExtractionGroup(documentExtractionGroup == null ? model.getDocumentExtractionGroup() : documentExtractionGroup);
        builder.E2BinitialFollowup(E2BinitialFollowup == null ? model.getE2BinitialFollowup() : E2BinitialFollowup);
        builder.E2BnullificationAmendment(E2BnullificationAmendment == null ? model.getE2BnullificationAmendment() : E2BnullificationAmendment);
        builder.E2BpreviewFileId(E2BpreviewFileId == null ? model.getE2BpreviewFileId() : E2BpreviewFileId);
        builder.documentExtractionStatusDescription(documentExtractionStatusDescription == null ? model.getDocumentExtractionStatusDescription() : documentExtractionStatusDescription);
        builder.id(id == null ? model.getId() : id);
        builder.name(name == null ? model.getName() : name);
        return builder.build();
    }
}