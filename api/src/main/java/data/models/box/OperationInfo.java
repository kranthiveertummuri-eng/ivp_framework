package data.models.box;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class OperationInfo {
    private String operationType;
    private String parentFolderId;
    private String description;
    private String folderName;
    private String fileId;
    private String downloadType;
}
