package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.antlr.runtime.ANTLRStringStream;
import utils.LocalizationUtils;

@AllArgsConstructor
public enum SourceGroup {
    UNGROUPED_DOCUMENTS("Ungrouped Documents"),
    INVALID_DOCUMENTS("Invalid Documents"),
    GROUP1("Group 1"),
    GROUP2("Group 2"),
    GROUP3("Group 3");

    private final String name;

    public String getName(){
        return LocalizationUtils.translate(name);
    }
}
