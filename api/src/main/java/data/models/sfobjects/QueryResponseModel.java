package data.models.sfobjects;

import lombok.Data;

import java.util.List;

@Data
public class QueryResponseModel {
    private int totalSize;
    private boolean done;
    private List<RecordModel> records;

}
