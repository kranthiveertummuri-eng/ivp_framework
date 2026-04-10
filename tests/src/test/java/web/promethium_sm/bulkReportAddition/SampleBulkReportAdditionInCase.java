package web.promethium_sm.bulkReportAddition;

import com.google.common.collect.ListMultimap;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.picklists.*;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;
import java.util.stream.Collectors;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_FDA;

public class SampleBulkReportAdditionInCase extends NoLoginWebTest {
    @TmsLinks({@TmsLink("ELEM-XXXXXX")})
    @Test(description = "Adding reports in cases")
    public void sampleBulkReportAdditionInCaseTest() {
        String businessUnit = BusinessUnit.BU_US_GBL.getCode();
        AppUser user = AppUser.SYSTEM_ADMIN_USER;
        int count = 0, requiredRecords=10;
        String caseId = "5005e00000RTMjkAAH";

        //Get All Party List from Database
        List<String> partyList = APIPageFactory.getRefPartyQuery()
                .getAllPartyNameForBU(businessUnit, user);

        //Get All Party Destination and Report Form for BU
        ListMultimap<String, String> destinationAndFormMap = APIPageFactory.getRefPartyAssociationQuery()
                .getReceiverNameAndReportFormMapForSubmission(partyList, user);

        System.out.println(destinationAndFormMap);

        for (String destinationName : destinationAndFormMap.keySet()){
            List<String> formNames = destinationAndFormMap.get(destinationName).stream().distinct().collect(Collectors.toList());

            for(String formName : formNames) {
                if (count < requiredRecords) {
                    System.out.println("=================================================");
                    System.out.println("Creating data for destination - " + destinationName);
                    System.out.println("Creating data for report form - " + formName);
                    System.out.println("=================================================");
                    APIPageFactory
                            .getAPIInsert()
                            .createReportForCase(caseId, buildReportModel(destinationName, formName, businessUnit));
                    count++;
                } else {
                    break;
                }
            }
            if(count>requiredRecords)
                break;
        }
    }

    private ReportModel buildReportModel(String destination, String form, String businessUnit){
        return new ReportModelBuilder()
                .caseVersion("0")
                .destination(destination)
                .reportForm(form)
                .reportTypePicklist(ReportTypePicklist.EXPEDITED)
                .outputTypePicklist(OutputTypePicklist.FINAL)
                .reportStatusPicklist(ReportStatusPicklist.SCHEDULED)
                .product("Wonder Drug")
                .license("FDA-2020-891-MKT-00002 | US | IND-WD444212 | INV")
                .licenseNumber("IND-WD444212")
                .licenseType("IND")
                .protectConfidentiality(false)
                .timeline("5")
                .businessUnit(businessUnit)
                .build();
    }

    private ReportModel getReportModel(){
        return new ReportModelBuilder()
                .caseVersion("0")
                .reportForm(E2B_R2_FDA.getReportForm())
                .reportTypePicklist(ReportTypePicklist.EXPEDITED)
                .outputTypePicklist(OutputTypePicklist.FINAL)
                .reportStatusPicklist(ReportStatusPicklist.SCHEDULED)
                .destination(SM_FDA_R2.getDestination())
                .product("Wonder Drug")
                .license("FDA-2020-891-MKT-00002 | US | IND-WD444212 | INV")
                .licenseNumber("IND-WD444212")
                .licenseType("IND")
                .protectConfidentiality(false)
                .timeline("5")
                .businessUnit(BusinessUnit.BU_US_GBL.getCode())
                .build();
    }
}
