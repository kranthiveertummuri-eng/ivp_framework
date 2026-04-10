package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ACKStatus {
    PENDING_ACK("Pending ACK"),
    NEGATIVE_ACK("Negative ACK generated"),
    POSITIVE_ACK("Positive ACK generated");

    private String name;
}
