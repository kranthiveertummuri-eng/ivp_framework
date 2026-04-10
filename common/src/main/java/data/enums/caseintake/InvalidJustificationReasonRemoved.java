package data.enums.caseintake;

import lombok.Getter;

@Getter
public enum InvalidJustificationReasonRemoved {
    NONE("None");
    String reason;

    InvalidJustificationReasonRemoved(String reason) {
        this.reason = reason;
    }


}