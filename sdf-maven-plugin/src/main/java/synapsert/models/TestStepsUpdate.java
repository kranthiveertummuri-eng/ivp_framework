package synapsert.models;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TestStepsUpdate {

    public int runStepId;
    public String result;
    public String actualResult;

}
