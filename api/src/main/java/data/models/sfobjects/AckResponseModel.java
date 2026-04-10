package data.models.sfobjects;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class AckResponseModel {

    private String errorMessage;
    private String errorId;
    private String errorCode;
}