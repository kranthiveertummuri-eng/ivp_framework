package data.enums.caseprocessing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum CaseOwner {

    QU_US_SUBMISSION("QU-US-Submission"),
    QU_SAFETY_DE("QU-Safety-Data Entry");

    private final String name;
}
