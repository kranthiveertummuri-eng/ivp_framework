package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

import java.io.File;
import java.util.List;

@Builder
@Data
public class QueryLetterComponentModel {
    String from;
    String to;
    String cc;
    String bcc;
    String subject;
    String emailBody;
    String timestamp;
    String status;
    List<File> attachments;

}
