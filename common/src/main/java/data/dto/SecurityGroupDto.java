package data.dto;

import lombok.Builder;
import lombok.Data;
import data.models.EditableModel;

import java.io.Serializable;

@Builder
@Data
public class SecurityGroupDto implements EditableModel<SecurityGroupDto>, Serializable {

    private String name;
    private String accessLevel;
    private String rowCause;

    @Override
    public SecurityGroupDto editOf(SecurityGroupDto model) {
        SecurityGroupDto.SecurityGroupDtoBuilder builder = SecurityGroupDto.builder();
        builder.name(name == null ? model.getName() : name);
        builder.accessLevel(accessLevel == null ? model.getAccessLevel() : accessLevel);
        builder.rowCause(rowCause == null ? model.getRowCause() : rowCause);
        return builder.build();
    }
}