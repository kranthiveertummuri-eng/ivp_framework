package data.picklists;

import lombok.Getter;

@Getter
public enum CodingStatus {
    NOT_STARTED,
    INITIATED,
    REQUESTED,
    CODED,
    MULTIPLE_FOUND,
    NOT_FOUND,
    ERROR
}
