package db.objects;

import db.models.RefIdfDrugDictModel;
import db.queries.objects.RefIdfDrugDictQueries;

public enum JDrugSnowflake {
    //IDF_CODE
    idf_1124007("1124007"),
    idf_111540001("111540001");
    String idfCode;

    JDrugSnowflake(String idfCode) {
        this.idfCode = idfCode;
    }

    public RefIdfDrugDictModel getProduct() {
        return RefIdfDrugDictQueries.getProductByIdfCode(idfCode);
    }

}
