package data.dto;

import data.picklists.DeviceCodingFieldSnowflake;
import data.picklists.InvestigatorTypeSnowflake;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ProductDeviceCodeDto {
    private InvestigatorTypeSnowflake investigatorType;
    private DeviceCodingFieldSnowflake deviceCodingField;
}
