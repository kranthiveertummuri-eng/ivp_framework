package data.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class SendMailDto {
    String toEmailAddress;
    String ccEmailAddress;
    String mailSubject;
    String mailBody;
    String fileName;
    String fileAttachmentPath;
    List<String> fileAttachments;

}
