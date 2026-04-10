package utils.wsc.api_query;

import data.sobjectfields.RefReporterQualificationFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefReporterQualificationQuery implements IRefReporterQualificationQuery {
    @Override
    public String getIdByReporterQualificationEn(String reporterQualificationEn, AppUser user) {
        String query = "SELECT " + RefReporterQualificationFields.ID.getName() + " FROM " + RefReporterQualificationFields.REF_REPORTER_QUALIFICATION_SOBJECT_NAME
                + " WHERE " + RefReporterQualificationFields.REPORTER_QUALIFICATION_EN.getName() + " = '" + reporterQualificationEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
