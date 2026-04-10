package web.caseintake.intakeitems.bulkprint.ELEM_99284.ELEM_99652;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class verifyBulkPrintSuccessSummaryAndIntakeTest extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel1;
    private InboxComponentModel intakeItemModel2;
    private List<InboxComponentModel> intakeList;
    private String FIRST_NAME = RandomString.make(5);
    private String LAST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-99652"), @TmsLink("ELEM-99642"), @TmsLink("ELEM-100465")})
    @Description("CI Bulk Print || n/n records get printed successfully || Summary Section and Intake Record Section")
    @Test(groups = {"ELEM-99652", "ELEM-99642","ELEM-100465", "Sanity", "Smoke", "SmokeV7", "BulkPrint", "SanityV7"})
    public void verifyBulkPrintNotificationSummaryAndIntakeTest() {
        intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_STANDARD_USER);
        intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_STANDARD_USER);

        String intakesItems = intakeItemModel1.getIntakeItem() + "," + intakeItemModel2.getIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel1, getPatientModel()))
                .add(new FillPatientComponentFeature(intakeItemModel2, getPatientModel()))
                .add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), true))
                .add(new VerifyBulkPrintBellNotificationMessage(intakesItems, true))
                .add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList()))
                .add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(), false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    public List<InboxComponentModel> intakeList() {
        intakeList = new ArrayList<>();
        intakeList.add(intakeItemModel1);
        intakeList.add(intakeItemModel2);
        return intakeList;
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .build();
    }
}
