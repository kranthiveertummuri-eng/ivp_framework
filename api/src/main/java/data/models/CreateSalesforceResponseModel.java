package data.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateSalesforceResponseModel {
    String response;
    String code;
    String message;
}
