package data.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PicklistDto {
    String code;
    String labelLocalized;
    String recordId;
    String valueKey;
}
