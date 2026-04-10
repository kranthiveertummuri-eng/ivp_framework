package data.models.sfobjects;

import lombok.Data;

import java.util.List;

@Data
public class ObjectCreationResponseModel {
    private String id;
    private Boolean success;
    private List<String> errors;
}
