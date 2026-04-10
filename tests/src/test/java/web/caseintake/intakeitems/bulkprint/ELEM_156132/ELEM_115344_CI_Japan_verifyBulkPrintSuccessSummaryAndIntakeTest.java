package web.caseintake.intakeitems.bulkprint.ELEM_156132;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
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
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class ELEM_115344_CI_Japan_verifyBulkPrintSuccessSummaryAndIntakeTest extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel1;
    private InboxComponentModel intakeItemModel2;
    private List<InboxComponentModel> intakeList;
    private String FIRST_NAME = RandomString.make(5);
    private String LAST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-115344")})
    @Description("Japan || CI Bulk Print || n/n records get printed successfully || Summary Section and Intake Record Section")
    @Test(groups = {"ELEM-115344", "Sanity", "BulkPrint", "SanityV7", "V7", "V7.2"})
    public void verifyBulkPrintNotificationSummaryAndIntakeTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.JP_USER);
        intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.JP_USER);

        String intakesItems = intakeItemModel1.getIntakeItem() + "," + intakeItemModel2.getIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel1, getPatientModel())).trigger(AppUser.GLOBAL_INTAKE_JAPAN_USER_1);
        add(new FillPatientComponentFeature(intakeItemModel2, getPatientModel())).triggerWithoutLogin();
        add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), true)).triggerWithoutLogin();
        add(new VerifyBulkPrintBellNotificationMessage(intakesItems, true)).triggerWithoutLogin();
        add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList())).triggerWithoutLogin();
        add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(), false)).triggerWithoutLogin();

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
