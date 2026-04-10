package data.picklists;

public enum Amendment_AmendmentReasonValues {

    AE_TERM_CHANGE_DUE_TO_INTERNAL_REVIEW_OR_EXPERT_OPINION("AE term change due to internal Review or Expert Opinion"),
    MEDDRA_CODE_CHANGE_DUE_TO_INTERNAL_REVIEW_OR_EXPERT_OPINION("MedDRA code change due to internal Review or Expert Opinion"),
    COMPANY_ASSESSMENT_CHANGE_DUE_TO_INTERNAL_REVIEW_OR_EXPERT_OPINION("Company Assessment change due to internal Review or Expert Opinion"),
    DATA_CORRECTION_DUE_TO_DATA_ENTRY_ERROR("Data Correction due to Data Entry Error"),
    DATA_CORRECTION_DUE_TO_RECONCILIATION_WITH_OTHER_DATABASE_OR_BUSINESS_PARTNER("Data Correction due to Reconciliation with other Database or Business Partner"),
    DATA_INCLUSION_OF_DUPLICATE_CASE("Data Inclusion of duplicate Case"),
    DATA_INCLUSION_OF_MISSED_INFORMATION("Data Inclusion of missed Information"),
    DUE_TO_ATTACHMENT_SUBMISSION("Due to Attachment Submission"),
    JP_ONLY_DUE_TO_PMDA_PARTIAL_ACCEPTANCE_ERROR("(JP Only) Due to PMDA Partial Acceptance Error"),
    JP_ONLY_DUE_TO_PMDA_INSTRUCTION("(JP Only) Due to PMDA Instruction"),
    JP_ONLY_DUE_TO_GRANTED_J_DRUG_CODE("(JP Only) Due to granted J Drug Code"),
    OTHER("Other");

    String value;

    Amendment_AmendmentReasonValues(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}