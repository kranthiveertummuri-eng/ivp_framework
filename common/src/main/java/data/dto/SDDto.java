package data.dto;

import data.models.EditableModel;
import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class SDDto implements EditableModel<SDDto> {
    String id;
    String storageFileType;
    String fileName;
    String createdDate;
    String documentStatus;
    String statusDescription;
    String e2bFileType;
    String reason;
    String groupName;
    String intake;
    String documentExtractionFormType;
    String justification;
    String documentValidity;
    String translateLanguage;
    String dateAttached;
    String invalidJustification;
    String triageStatus;
    String primaryReporterCountry;
    String primarySuspectProduct;
    String formulation;
    boolean isProtected;
    boolean isEnabled;

    @Override
    public SDDto editOf(SDDto model) {
        SDDto.SDDtoBuilder builder = SDDto.builder();
        builder.id(id == null ? model.getId() : id);
        builder.storageFileType(storageFileType == null ? model.getStorageFileType() : storageFileType);
        builder.fileName(fileName == null ? model.getFileName() : fileName);
        builder.createdDate(createdDate == null ? model.getCreatedDate() : createdDate);
        builder.documentStatus(documentStatus == null ? model.getDocumentStatus() : documentStatus);
        builder.statusDescription(statusDescription == null ? model.getStatusDescription() : statusDescription);
        builder.e2bFileType(e2bFileType == null ? model.getE2bFileType() : e2bFileType);
        builder.reason(reason == null ? model.getReason() : reason);
        builder.groupName(groupName == null ? model.getGroupName() : groupName);
        builder.intake(intake == null ? model.getIntake() : intake);
        builder.documentExtractionFormType(documentExtractionFormType == null ? model.getDocumentExtractionFormType() : documentExtractionFormType);
        builder.justification(justification == null ? model.getJustification() : justification);
        builder.documentValidity(documentValidity == null ? model.getDocumentValidity() : documentValidity);
        builder.translateLanguage(translateLanguage == null ? model.getTranslateLanguage() : translateLanguage);
        builder.dateAttached(dateAttached == null ? model.getDateAttached() : dateAttached);
        builder.triageStatus(triageStatus == null ? model.getTriageStatus() : triageStatus);
        builder.primarySuspectProduct(primaryReporterCountry == null ? model.getPrimaryReporterCountry() : primaryReporterCountry);
        builder.primarySuspectProduct(primarySuspectProduct == null ? model.getPrimarySuspectProduct() : primarySuspectProduct);
        builder.formulation(formulation == null ? model.getFormulation() : formulation);
        return builder.build();
    }


}
