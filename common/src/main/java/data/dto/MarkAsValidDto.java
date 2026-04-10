package data.dto;

import data.picklists.InboxValidReason;
import data.enums.caseintake.ItemsCategory;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class MarkAsValidDto {
    private ItemsCategory category;
    private String user;
    private boolean isMarkAsValid;
    private String errorMessage;
    private int numberOfRecordToSelect;
    private InboxValidReason validReason;
    private boolean clickCancel;
}
