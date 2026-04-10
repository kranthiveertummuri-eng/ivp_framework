package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AcknowledgmentWrongValue {
    ACK_WRONG_DATA_VALUE("2021/12/12T14:22:11Z"),
    REPORT_INSTANCE_ID_ABSENT_IN_SF_VALUE("a4b3B000000Bk9PQAS"),
    REPORT_INSTANCE_ID_WRONG_FORMAT_VALUE("111"),
    ACKNOWLEDGMENT_STATUS_WRONG_VALUE("043");

    private final String acknowledgmentWrongValue;

}