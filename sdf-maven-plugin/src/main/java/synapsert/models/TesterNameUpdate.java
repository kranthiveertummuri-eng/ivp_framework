package synapsert.models;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class TesterNameUpdate {
    int testCycleId;
    String testerName;
    List<Integer> runIds;
    Boolean notifyTester;
    
}
