package synapsert.models;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class TestCasesModel {
    String testId;
    String status;
    String extendReport;

    @Override
    public String toString() {
        return new StringBuffer(testId).append(",")
                .append(status)
                .append(",")
                .append(extendReport)
                .toString();
    }
}