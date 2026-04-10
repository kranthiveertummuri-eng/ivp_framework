package data.models.box;

import lombok.Data;

@Data
public class FileVersion {
    private String type;
    private String id;
    private String sha1;
}
