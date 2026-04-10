package data.models.sfobjects;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ReportDocumentModel {
    String documentType;
    String fileName;
    String description;
    String dateAdded;
    String versionNum;
}