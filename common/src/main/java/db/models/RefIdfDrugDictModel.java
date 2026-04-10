package db.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefIdfDrugDictModel {
    private String idfCode;
    private String drugNameBasic;
    private String generalName;
}
