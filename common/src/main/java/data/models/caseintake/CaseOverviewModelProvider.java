package data.models.caseintake;

import data.picklists.CaseValidity;
import data.picklists.InvalidJustificationSnowflake;

import java.util.List;

public class CaseOverviewModelProvider {

    public static CaseComponentModel getInvalidCaseANDOtherAndDescriptionModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.OTHER)
                .build();
    }

    public static CaseComponentModel getDescriptionFilledModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.OTHER)
                .invalidCaseDescription("description of Justification")
                .build();
    }

    public static CaseComponentModel getInvalidCaseANDEventJustificationModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.EVENT_INFORMATION_MISSING)
                .build();
    }

    public static CaseComponentModel getInvalidCaseANDSuspectJustificationModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.SUSPECT_PRODUCT_INFORMATION_MISSING)
                .build();
    }

    public static CaseComponentModel getInvalidCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .build();
    }

    public static CaseComponentModel getValidCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.VALID_CASE)
                .build();
    }

    public static CaseComponentModel getNonCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.NON_CASE)
                .build();
    }

    public static CaseComponentModel getPassCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.PASS_THROUGH_CASE)
                .build();
    }

    public static List<CaseComponentModel> getFilledOverviewList() {
        return List.of(getInvalidCaseANDOtherAndDescriptionModel(), getInvalidCaseANDEventJustificationModel(), getInvalidCaseANDSuspectJustificationModel());
    }

    public static List<CaseComponentModel> getEnabledList() {
        return List.of(getInvalidCaseModel(), getValidCaseModel(), getNonCaseModel(), getPassCaseModel());
    }
}
