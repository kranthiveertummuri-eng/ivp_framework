package data.enums.caseprocessing;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TaskEnum {
    ENTER_NULL_FLAVORS("Enter Null Flavors"),
    DE_COMPLETE("DE Complete"),
    QC_COMPLETE("QC Complete"),
    QC_COMPLETE_2("QC Complete 2"),
    MR_COMPLETE("MR Complete"),
    PERFORM_DATA_VERIFICATION_CHECKS("Perform Data Verification Checks"),
    FINALIZATION_COMPLETE("Finalization Complete"),
    FINALIZATION_COMPLETE_2("Finalization Complete 2"),
    EVALUATE_CASE_FOR_SUBMISSION("Evaluate Case For Submission"),
    SUBMISSION_COMPLETE("Submission Complete"),

    ENTER_LOCAL_DATA("Enter Local Data"),
    ENTER_LOCAL_DATA_2("Enter Local Data 2");

    private String name;
}
