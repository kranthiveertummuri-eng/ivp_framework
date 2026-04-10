package synapsert.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ModifyTestCases {
    private int testCycleId;
    private String testCycleName;
    private List<String> addTestCaseKeys;
    private List<String> removeTestCaseKeys;
}
