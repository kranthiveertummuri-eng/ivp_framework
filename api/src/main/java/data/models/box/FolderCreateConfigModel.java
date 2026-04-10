package data.models.box;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class FolderCreateConfigModel implements IConfigHandler {
    private String configType;
    private String consumerId;
    private String boxAppUserId;
    private boolean targetOperation;
    private TargetInfo targetInfo;
    private List<OperationInfo> operationInfo;
}
