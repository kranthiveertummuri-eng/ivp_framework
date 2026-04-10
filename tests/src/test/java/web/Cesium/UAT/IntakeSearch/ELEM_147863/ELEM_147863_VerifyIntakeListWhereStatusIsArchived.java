package web.Cesium.UAT.IntakeSearch.ELEM_147863;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.Section;
import data.sobjectfields.CSRVersionFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeSearchPageFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.intakesearch.ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;


public class ELEM_147863_VerifyIntakeListWhereStatusIsArchived extends CIBaseWebTest {


    private IntakeComponentModel getIntake1Model() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE01").getINTAKE_NUMBER().get(0))).build();
    }

    private IntakeComponentModel getIntake2Model() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE02").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE02").getINTAKE_NUMBER().get(0))).build();
    }

    private IntakeComponentModel getIntake3Model() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE03").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-147863-INTAKE03").getINTAKE_NUMBER().get(0))).build();
    }

    ArrayList<String> allIntakes = new ArrayList<>();
    ArrayList<String> allUnarchivedIntake = new ArrayList<>();
    ArrayList<String> allArchivedIntake = new ArrayList<>();
    private String manufacturerReceiptDate = "18-JAN-2024";

    Map<String, String> patientFieldValue = Map.of(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "Joe",
            UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "Smith",
            UiSheetLabelsFromSnowflake_D_L.INITIALS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "Mr",
            UiSheetLabelsFromSnowflake_A_C.AGE_AT_ONSET__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "18",
            UIStrings.UNIT, "Year",
            UiSheetLabelsFromSnowflake_D_L.GENDER__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "Female",
            UiSheetLabelsFromSnowflake_M_Z.PATIENT_SUBJECT_ID__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), "PAT123");


    @TmsLinks({@TmsLink("ELEM-147863")})
    @Description("UAT | Case Intake | Intake Search | Verify Intake list where status is 'Archived' by using the archived intake status value")
    @Test(groups = {"ELEM-147863", "UAT", "Cesium", "V7.2"})
    public void ELEM_147863_VerifyIntakeListWhereStatusIsArchived() {

        Collections.addAll(allIntakes, getIntake1Model().getIntakeNumber(), getIntake2Model().getIntakeNumber(), getIntake3Model().getIntakeNumber());
        Collections.addAll(allUnarchivedIntake, getIntake1Model().getIntakeNumber(), getIntake2Model().getIntakeNumber());
        Collections.addAll(allArchivedIntake, getIntake3Model().getIntakeNumber());

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntake3Model().getIntakeId(), getIntake3Model())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new ConvertInProgressIntakeToArchive(ArchiveJustificationSnowflake.NON_COMPANY_PRODUCT_RELATED_REPORTS)).triggerWithoutLogin();
        add(new OpenIntakeSearchPageFeature()).triggerWithoutLogin();
        UnifiedPageFactory.getIntakeSearchPage().setValueToInputField(Section.CASE_OVERVIEW.getValue(), CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel(), manufacturerReceiptDate);
        add(new VerifyIntakeStatusOptionsAndSelectInIntakeSearchScreen(UIStrings.INTAKE_STATUS, ItemStatus.ARCHIVED.getLabel())).triggerWithoutLogin();
        add(new ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage(allArchivedIntake)).triggerWithoutLogin();
        add(new VerifyIntakeStatusOptionsAndSelectInIntakeSearchScreen(UIStrings.INTAKE_STATUS, UIStrings.NONE)).triggerWithoutLogin();
        add(new AddFieldsValuesInIntakeSearchScreen(Section.PATIENT.getValue(), patientFieldValue)).triggerWithoutLogin();
        add(new ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage(allUnarchivedIntake)).triggerWithoutLogin();
        add(new ClickOnIncludeArchiveRecordsCheckboxAndVerify()).triggerWithoutLogin();
        add(new ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage(allIntakes)).triggerWithoutLogin();
    }
}