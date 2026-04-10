package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TaskPriority {
    NONE("None"),
    LOW("Low"),
    HIGH("High"),
    MEDIUM("Medium");


    private String name;
}
