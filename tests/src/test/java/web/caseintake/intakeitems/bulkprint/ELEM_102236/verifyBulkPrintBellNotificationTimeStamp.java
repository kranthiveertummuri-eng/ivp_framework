package web.caseintake.intakeitems.bulkprint.ELEM_102236;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBellNotificationTime;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintPDFSummarySectionReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.verifyGenerateIntakeBulkPrintFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class verifyBulkPrintBellNotificationTimeStamp extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel1;
    private InboxComponentModel intakeItemModel2;
    private List<InboxComponentModel> intakeList;

    @TmsLinks({@TmsLink("ELEM-99652"),@TmsLink("ELEM-99642"), @TmsLink("ELEM-100465")})
    @Description("CI Bulk Print || n/n records get printed successfully || Summary Section and Intake Record Section")
    @Test
    public void verifyBulkPrintNotificationSummaryAndIntakeTest() {
        intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();

        String intakesItems = intakeItemModel1.getIntakeItem() + "," + intakeItemModel2.getIntakeItem();
        add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), true))
                .add(new VerifyBulkPrintBellNotificationTime(intakesItems, true, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList()))
                //   .add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(),false))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    public List<InboxComponentModel> intakeList() {
        intakeList = new ArrayList<>();
        intakeList.add(intakeItemModel1);
        intakeList.add(intakeItemModel2);
        return intakeList;
    }


}
