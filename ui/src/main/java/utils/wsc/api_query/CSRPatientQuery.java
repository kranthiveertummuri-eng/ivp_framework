package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.CSRReporterFields;
import data.sobjectfields.PatientFields;
import utils.wsc.WSC;

public class CSRPatientQuery implements ICSRPatientQuery{
    @Override
    public String getPatientIdByCaseNumber(String caseNumber){
        String query = "SELECT " + PatientFields.ID.getName()
                + " FROM " + PatientFields.CSR_PATIENT_SOBJECT_NAME
                + " WHERE " + PatientFields.CASE_NUMBER.getName() + "='" + caseNumber + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getId();
    }
}
