package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalProductFieldsBooleanDto {
    private Boolean productName;
    private Boolean approvalName;
    private Boolean productIndicator;
    private Boolean productCategory;
}
