package data.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ModifyXmlModelDto {
    String XmlFileName;
    String ModifiedXmlPath;
    String replacedString;
    String ZipFolderPath;
}
