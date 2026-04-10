package db.objects;

import db.models.RefMedDraSynMappingModel;
import db.queries.objects.VwRefMedDraSynMappingQueries;

public enum RefMedDraSynMappingSnowflake {

    //SYNONYM_ID
    SYN_537669("SYN_537669"),
    SYN_28310("SYN_28310"),
    SYN_75675("SYN_75675"),
    SYN_47511("SYN_47511"),
    SYN_20397("SYN_20397"),
    SYN_563062("SYN_563062");

    String synonymId;

    RefMedDraSynMappingSnowflake(String synonymId) {
        this.synonymId = synonymId;
    }

    public RefMedDraSynMappingModel getEvent() {
        return VwRefMedDraSynMappingQueries.getEventBySynonymId(synonymId);
    }

}
