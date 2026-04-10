package data.models.box;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FileDownloadConfigModel implements IConfigHandler {
    private String configType;
    private String consumerId;
    private String boxAppUserId;
    private boolean targetOperation;
    private TargetInfo targetInfo;
    private OperationInfo operationInfo;
}