package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class DVRDto {
    private boolean isOpenReport;
    private boolean isDataPresent;
    private boolean isCloseReport;
}
