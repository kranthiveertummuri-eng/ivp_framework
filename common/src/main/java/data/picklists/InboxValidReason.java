package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InboxValidReason {
    ADDITIONAL_INFORMATION_RECEIVED("Additional Information received"),
    OTHER("Other");

    private String name;
}