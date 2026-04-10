package data.dto;

import data.enums.E2bType;
import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class EmailDto {
    private String attachmentFileName;
    private String inboxId;
}
