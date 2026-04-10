package db.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefStudyHierarchyModel {
    private String licenseTypeLocalized;
    private String licenseName;
    private String clinicalNameLocalized;
    private String approvalNameLocalized;
    private String genericNameLocalized;
    private String productNameLocalized;
    private String blindedProductNameLocalized;
    private String studyProductNameLocalized;
    private String studyCode;
    private String studyTitle;
    private String protocolNum;
    private String isPrimary;
    private String studyArmProdVarCode;
    private String studyArmNameLocalized;
    private String formulationLocalized;
    private String country;
    private String licenseProductType;
}
