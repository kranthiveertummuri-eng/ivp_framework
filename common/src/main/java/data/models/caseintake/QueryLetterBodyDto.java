package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

import java.io.File;
import java.util.List;

@Builder
@Data
public class QueryLetterBodyDto {
    private String tableName;
    private List<String> columnNames;
    private List<String> columnLabels;
    private String caseTableProduct;
    private String caseTableRecordNumber;
    private String caseTableAdverseEvent;
    private String productName;
    private String productIndication;
}
