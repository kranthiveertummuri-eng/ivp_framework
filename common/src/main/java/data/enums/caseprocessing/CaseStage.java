package data.enums.caseprocessing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum CaseStage {

    DATA_ENTRY("Data Entry", "Data_Entry"),
    REVIEW("Review", "Review"),
    SKIPPED_REVIEW("Skipped Review", "Skipped Review"),
    FINALIZATION("Finalization", "Finalization"),
    SUBMISSION("Submission", "Submission"),
    CLOSED("Closed", "CASE_CLOSED"),

    LOCAL_DATA_ENTRY("Local Data Entry", "LOCAL_DATA_ENTRY");

    private String name;
    private String apiName;

    public String getName(){
        return LocalizationUtils.translate(name);
    }
}
