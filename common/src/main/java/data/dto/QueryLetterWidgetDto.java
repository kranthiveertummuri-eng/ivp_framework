package data.dto;

import lombok.*;

import java.util.HashMap;
import java.util.List;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class QueryLetterWidgetDto {
    private int letterId;
    private String status;
    private String sender;
    private String timestamp;
}
