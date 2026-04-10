package web.caseintake.japan.ELEM_145403;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.dto.SDDto;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.chromium.OpenCaseIntakeAppAndOpenIntakeByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import repository.e2b.IntakeModelsFromE2BR3DataProvider;
import util.e2b.E2BXmlDeserializer;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;

public class R3PMDAJapanE2BReport_SectionD_PatientCharacteristics extends NoLoginWebTest {

    private InboxComponentModel inbox;
    private E2BR3 r3;

    private final String XML_FILE_NAME ="I-r3-PMDA_encoded_D.3_D.4_D.5_D.6_4.xml";

    @TmsLinks({@TmsLink("ELEM-106687")})
    @Description("E2B R3 PMDA| Verify data is mapped and populated correctly for all fields under section D.3, D.4, D.5, D.6 Patient Characteristics")
    @Test(groups = {"JAPAN", "ELEM-106687"})
    public void R3PMDAJapanE2BReport_SectionD_PatientCharacteristicsTest() {
        r3 = E2BXmlDeserializer.deserializeR3Xml(new File("src/test/resources/"+XML_FILE_NAME));
        File file = getUniqueE2bR3PMDAForm(XML_FILE_NAME);
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        System.out.println("Inbox Number : " + inbox.getInboxItem());
        PatientComponentModel patientModel = IntakeModelsFromE2BR3DataProvider.getPatientFromE2BR3(r3);
        patientModel.setDateOfBirth(null);
        patientModel.setLastMenstrualPeriod(formatLmpDate(patientModel.getLastMenstrualPeriod()));

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inbox, getSDModel(), expectedE2BData(patientModel)))
                .trigger();

        IntakeComponentModel intakeModel = SOQLHelpers.getIntakeModelByInboxId(inbox.getId(), UserType.JP_USER);
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                .add(new VerifyPatientAllFieldsFeature(inbox, patientModel))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(LocalizationUtils.translate(DocumentExtractionStatusCIIB.EXTRACTED.getName()))
                .build();
    }

    private Map<String, String> expectedE2BData(PatientComponentModel patientModel) {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("D.3",patientModel.getWeight().toString().substring(0, patientModel.getWeight().toString().indexOf(".")));
        expectedData.put("D.4", patientModel.getHeight().toString().substring(0,patientModel.getHeight().toString().indexOf(".")));
        expectedData.put("D.5", patientModel.getGender());
        expectedData.put("D.6", patientModel.getLastMenstrualPeriod());
        return expectedData;
    }

    private String formatLmpDate(String date)  {
        SimpleDateFormat dt = new SimpleDateFormat("dd-MMM-yyyy");
        Date date1 = null;
        try {
            date1 = dt.parse(date);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        SimpleDateFormat dt1 = new SimpleDateFormat("yyyy-MM-dd");
        return dt1.format(date1);
    }
}
