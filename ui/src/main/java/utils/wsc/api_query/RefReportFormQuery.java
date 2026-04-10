package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.RefFormulationFields;
import data.sobjectfields.RefReportFormFields;
import utils.wsc.WSC;


public class RefReportFormQuery implements IRefReportFormQuery {
    @Override
    public String getIdByFormNameEn(String formNameEn, AppUser user) {
        String query = "SELECT " + RefReportFormFields.ID.getName() + " FROM " + RefReportFormFields.REF_REPORT_FORM_SOBJECT_NAME
                + " WHERE " + RefReportFormFields.FORM_NAME_EN.getName() + " = '" + formNameEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
