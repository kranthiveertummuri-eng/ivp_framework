package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Messages {
    MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS("Do you want %s to be added to existing Groups and newly created Groups?"),
    MESSAGE_SWITCH_OFF_ADD_TO_ALL_GROUPS("Do you want %s to be left out in existing Groups however system would not add the file to newly created Groups?");
    private final String message;
}