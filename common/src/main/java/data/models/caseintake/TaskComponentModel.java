package data.models.caseintake;

import data.picklists.TaskPriority;
import lombok.Builder;
import lombok.Data;
import data.models.EditableModel;

@Data
@Builder
public class TaskComponentModel implements EditableModel<TaskComponentModel> {
    String subject;
    TaskPriority priority;
    String description;
    String assignedUser;

    @Override
    public TaskComponentModel editOf(TaskComponentModel model) {
        TaskComponentModelBuilder builder = TaskComponentModel.builder();
        builder.subject(subject == null ? model.getSubject() : subject);
        builder.priority(priority == null ? model.getPriority() : priority);
        builder.description(description == null ? model.getDescription() : description);
        builder.assignedUser(assignedUser == null ? model.getAssignedUser() : assignedUser);
        return builder.build();

    }
}
