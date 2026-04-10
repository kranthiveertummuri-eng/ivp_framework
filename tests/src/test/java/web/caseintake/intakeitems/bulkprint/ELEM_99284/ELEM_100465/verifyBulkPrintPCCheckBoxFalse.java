package web.caseintake.intakeitems.bulkprint.ELEM_99284.ELEM_100465;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class verifyBulkPrintPCCheckBoxFalse extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel1;
    private InboxComponentModel intakeItemModel2;
    private List<InboxComponentModel> intakeList;
    private String FIRST_NAME = RandomString.make(5);
    private String LAST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-100461")})
    @Description("CI Bulk Print || n/n records get printed successfully || Summary Section and Intake Record Section")
    @Test
    public void verifyBulkPCCheckBoxSelected() {
        intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();

        String intakesItems = intakeItemModel1.getIntakeItem() + "," + intakeItemModel2.getIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel1, getPatientModel()))
                .add(new FillPatientComponentFeature(intakeItemModel2, getPatientModel()))
                .add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), false))
                .add(new VerifyBulkPrintBellNotificationMessage(intakesItems, true))
                .add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList()))
                .add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(),true))
                .trigger();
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
