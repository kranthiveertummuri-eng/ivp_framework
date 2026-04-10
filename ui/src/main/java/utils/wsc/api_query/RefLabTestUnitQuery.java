package utils.wsc.api_query;

import data.sobjectfields.RefLabTestUnitFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefLabTestUnitQuery implements IRefLabTestUnitQuery {

    @Override
    public String getIdByLabTestUnitEn(String labTestUnitEn, AppUser user) {
        String query = "SELECT " + RefLabTestUnitFields.ID.getName() + " FROM " + RefLabTestUnitFields.REF_LAB_TEST_UNIT_SOBJECT_NAME
                + " WHERE " + RefLabTestUnitFields.LAB_TEST_UNIT_EN.getName() + " = '" + labTestUnitEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
