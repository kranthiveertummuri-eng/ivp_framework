package data.models.docprocessing;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
@Data
@Getter
public class DocProcessingResults {
    private UpdatedRecords updatedRecords;
    private CreatedRecords createdRecords;
}
