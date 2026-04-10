package data.models.sfobjects;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
public class AckResponseDetailsModel {

    private List<AckResponseModel> errorDetails;
}