package web.caseintake.intakeitems.bulkprint.ELEM_112851;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBellNotificationMessage;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintPDFSummarySectionReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.verifyGenerateIntakeBulkPrintFeature;
import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.japan.caseintake.bulkprint.VerifyBulkPrintBellNotificationTimeJPFeature;
import domain.web.featuresimpl.japan.caseintake.bulkprint.VerifyBulkPrintPDFTimestampJPFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class VerifyJapanBulkPrintTest extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel1;
    private InboxComponentModel intakeItemModel2;
    private List<InboxComponentModel> intakeList;
    private String FIRST_NAME = RandomString.make(5);
    private String LAST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-115356"), @TmsLink("ELEM-115360"), @TmsLink("ELEM-115395")})
    @Description("Japan || CI Bulk Print || PDF Report Generation || Protect Confidentiality check box is TRUE")
    @Test(groups = {"ELEM-115356", "ELEM-115395","ELEM-115360", "Formal", "Regression","Smoke", "Japan"})
    public void verifyJapanBulkPrintTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.JP_USER);
        intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.JP_USER);

        String intakesItems = intakeItemModel1.getIntakeItem() + "," + intakeItemModel2.getIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel1, getPatientModel()))
                .add(new FillPatientComponentFeature(intakeItemModel2, getPatientModel()))
                .add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), true))
                .add(new VerifyBulkPrintBellNotificationTimeJPFeature(intakesItems, false, AppUser.GLOBAL_INTAKE_JAPAN_USER_1))
                .add(new VerifyBulkPrintPDFTimestampJPFeature(intakesItems, AppUser.GLOBAL_INTAKE_JAPAN_USER_1))
                .add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList()))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))
                .add(new ClosePrintReportWindowFeature())
                .add(new verifyGenerateIntakeBulkPrintFeature(intakeList(), false))
                .add(new VerifyBulkPrintBellNotificationMessage(intakesItems, true))
                .add(new VerifyBulkPrintPDFSummarySectionReportFeature(intakeList()))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .trigger(AppUser.GLOBAL_INTAKE_JAPAN_USER_1);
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
    private List<PrintDto> getVerifyPrintModel(boolean isProtected) {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto(LocalizationUtils.translate("Patient > Patient Details"), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), isProtected ? LocalizationUtils.translate("PROTECTED") : FIRST_NAME));
        model.add(new PrintDto(LocalizationUtils.translate("Patient > Patient Details"), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), isProtected ? LocalizationUtils.translate("PROTECTED") : LAST_NAME));
        return model;
    }
}
