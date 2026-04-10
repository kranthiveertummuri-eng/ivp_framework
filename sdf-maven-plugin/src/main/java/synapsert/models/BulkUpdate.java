package synapsert.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class BulkUpdate {
    private int testCycleId;
    private String testerName;
    private List<Integer> runIds;
    private Boolean notifyTester;
}