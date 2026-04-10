package data.models.dvr;

import data.models.docprocessing.UpdatedRecords;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
@Data
@Getter
public class DVRResults {
    private UpdatedRecords updatedRecords;
}
