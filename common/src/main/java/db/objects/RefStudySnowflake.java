package db.objects;

import db.models.RefStudyHierarchyModel;
import db.queries.objects.VwRefStudyHierarchyQueries;

import java.util.List;
import java.util.stream.Collectors;

public enum RefStudySnowflake {

    WONDER_VACCINE_VS_PLACEBO_ARM_005_VPV_010("ARM-005V.PV-010"),
    STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009("ARM-003.PV-009"),
    ABC_001_ARM_001_PV_002("ARM-001.PV-002"),
    ABC_001_ARM_003_PV_002("ARM-003.PV-002"),
    IVP_001_ARM_018_PV_014("ARM-018.PV-014"),
    STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002("ARM-002.PV-002"),
    PROBIOTIX_VS_PLACEBO_ARM_WHO_PRO_008_WHO_PP_3459029("ARM-WHO-PRO-008.WHO-PP-3459029"),
    PROBIOTIX_VS_PLACEBO_ARM_WHO_PRO_002_WHO_PP_3459029("ARM-WHO-PRO-002.WHO-PP-3459029"),
    MMR_VACCINE_ARM_0008_PV_010("ARM-008V.PV-010"),
    MMR_VACCINE_ARM_0008_PV_010_BE_LIC("ARM-008V.PV-010-BE-LIC"),
    MMR_VACCINE_ARM_0002_PV_010("ARM-002V.PV-010"),
    AMOX_ARM_WH0_ANT_015_WHO_PP_3733123("ARM-WHO-ANT-015.WHO-PP-3733123"),
    ASTHMA_INHALER_ARM_002D_PV_012("ARM-002D.PV-012"),
    OPEN_LABEL_ARM_021_PV_015("ARM-021.PV-015"),
    M5A03_IVPMIGR_759567("ivpmigr-759567"),
    IST_145_005_IVPMIGR_812781("ivpmigr-812781"),
    WH001_ARM008VPV_012("ARM-008V.PV-012"),
    ZZPAG004_TEMP_20240826_131503("TEMP-20240826-131503"),
    ZZPAG004_TEMP_20240826_114558("TEMP-20240826-114558"),
    ASTHMA_INHALER_ARM_005D_PV_012("ARM-005D.PV-012"),
    WHO_PRO_001_ARM_WHO_PRO_001_PV_018_TEST("ARM-WHO-PRO-001.PV-018_TEST"),
    WHO_PRO_001_ARM_WHO_PRO_001_PV_099_COVID2("ARM-WHO-PRO-001.PV-099-COVID2"),
    OXYGEN_MASK_ARM_VAL_83_1_PV_018_TEST("ARM-VAL-83-1.PV-018_TEST"),
    OXYGEN_MASK_ARM_WHO_PRO_001("ARM-WHO-PRO-001"),
    OXYGEN_MASK_ARM_WHO_PRO_002_PV_018_TEST("ARM-WHO-PRO-002.PV-018_TEST"),

    ;

    public String studyArmProdVarCode;

    RefStudySnowflake(String studyArmProdVarCode) {
        this.studyArmProdVarCode = studyArmProdVarCode;
    }

    public RefStudyHierarchyModel getStudy() {
        return VwRefStudyHierarchyQueries.getStudyByStudyArmCode(studyArmProdVarCode);
    }

    public static RefStudyHierarchyModel getStudyByStudyArmCodeWithLowestStudyArmSeqId(List<RefStudySnowflake> studies) {
        return VwRefStudyHierarchyQueries.getStudyByStudyArmCodeWithLowestStudyArmSeqId(studies.stream().map(el->el.studyArmProdVarCode).collect(Collectors.toList()));
    }

}
