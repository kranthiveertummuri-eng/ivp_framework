package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;
import data.SystemProperties;
import data.enums.AppUser;
import utils.wsc.WSC;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CSRReportQuery implements ICSRReportQuery {

    @Override
    public List<String> getCaseReportsIdsByCaseId(String caseId, AppUser user) {
        try {
            String query = "SELECT id FROM " + SystemProperties.CS_PACKAGE + "__CSR_Report__c WHERE " + SystemProperties.CS_PACKAGE + "__CSR__c = '" + caseId + "'";
            return Arrays.stream(WSC.queryAsUser(query, user))
                    .map(SObject::getId)
                    .collect(Collectors.toList());
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            return null;
        }
    }

    @Override
    public String getReportIdByCaseNumber(String caseNumber, String destination, String reportform, AppUser user) {
        String csPackage=SystemProperties.CS_PACKAGE;
        String corePackage=SystemProperties.CORE_PACKAGE;
        try {
            String query = "Select Id from "+csPackage+"__CSR_Report__c where "+csPackage+"__CSR__r."+corePackage+"__CSR_Number__c='"+caseNumber+"' and  " +
                    csPackage+"__Destination__r."+corePackage+"__Name_EN__c='"+destination+"' and "+csPackage+"__Report_Form__r."+corePackage+"__Form_Name_EN__c='"+reportform+"'";
            return WSC.queryAsUser(query, user)[0].getId();

        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            return null;
        }
    }
}