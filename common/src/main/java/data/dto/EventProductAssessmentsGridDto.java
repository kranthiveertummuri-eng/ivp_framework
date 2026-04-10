package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class EventProductAssessmentsGridDto {
    private String event;
    private String productName;
    private LocalDate startDate;
    private String seriousness;
}
