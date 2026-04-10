package data.dto;

import data.enums.E2bType;
import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class E2bDto {
    private E2bType e2bType;
    private String xmlName;
    private String inboxId;
}
