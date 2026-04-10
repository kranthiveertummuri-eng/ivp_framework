package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class RouteCaseBackwardsDto {

    private String selectAPreviousStage;
    private String enterRoutingComment;
    private String taskSubject;
    private String taskDescription;
    private String taskAssignee;
    private String taskDueDate;

}
