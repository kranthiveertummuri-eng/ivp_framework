package db.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefMedDraSynMappingModel {
    private String synonymId;
    private String synonymDescription;
    private String jsonDataSocNameLocalized;
    private String jsonDataHlgtNameLocalized;
    private String jsonDataHltNameLocalized;
    private String jsonDataLltNameLocalized;
    private String jsonDataPtNameLocalized;
}
