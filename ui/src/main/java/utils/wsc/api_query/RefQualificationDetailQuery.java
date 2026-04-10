package utils.wsc.api_query;

import data.sobjectfields.RefQualificationDetailFields;
import utils.wsc.WSC;
import utils.TestContext;

public class RefQualificationDetailQuery implements IRefQualificationDetailQuery {

    @Override
    public String getQualificationDetailName_JA(String id) {
        String query = "SELECT " + RefQualificationDetailFields.QUALIFICATION_NAME_JA.getName()
                + " FROM " + RefQualificationDetailFields.QUALIFICATION_DETAIL_SOBJECT_NAME
                + " WHERE " + RefQualificationDetailFields.ID.getName() + " = '" + id + "'";
        return WSC.queryAsUserCached(query, TestContext.getAppUser())[0].getField(RefQualificationDetailFields.QUALIFICATION_NAME_JA.getName()).toString();
    }

}
