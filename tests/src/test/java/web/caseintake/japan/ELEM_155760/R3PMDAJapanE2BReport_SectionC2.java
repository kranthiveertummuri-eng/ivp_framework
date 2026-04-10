package web.caseintake.japan.ELEM_155760;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.dto.SDDto;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterAllFieldsFeature;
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
import java.util.HashMap;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;

public class R3PMDAJapanE2BReport_SectionC2 extends NoLoginWebTest {

    private InboxComponentModel inbox;
    private E2BR3 r3;

    @TmsLinks({@TmsLink("ELEM-106680")})
    @Description("E2B R3 PMDA | Verify data is mapped and populated correctly for all fields under section C.2.r")
    @Test(groups = {"JAPAN", "ELEM-106680"})
    public void R3PMDAJapanE2BReport_SectionC2Test() {
        r3 = E2BXmlDeserializer.deserializeR3Xml(new File("src/test/resources/I-r3-PMDA_encoded_C.2.r.xml"));
        File file = getUniqueE2bR3PMDAForm("I-r3-PMDA_encoded_C.2.r.xml");
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        System.out.println("Inbox Number : " + inbox.getInboxItem());
        ReportersComponentModel reporterModel = IntakeModelsFromE2BR3DataProvider.getReporterFromE2BR3(r3);
        System.out.println(reporterModel);
        reporterModel.setOrganisation("製薬組織");
        reporterModel.setDepartment("安全部門");

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inbox, getSDModel(), expectedE2BData(reporterModel)))
                .trigger();

        IntakeComponentModel intakeModel = SOQLHelpers.getIntakeModelByInboxId(inbox.getId(), UserType.JP_USER);
        InboxComponentModel inboxModelWithIntakeDetails = InboxComponentModel.builder().id(intakeModel.getIntakeId()).intakeItem(intakeModel.getIntakeNumber()).build();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                .add(new VerifyReporterAllFieldsFeature(inboxModelWithIntakeDetails, reporterModel))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(LocalizationUtils.translate(DocumentExtractionStatusCIIB.EXTRACTED.getName()))
                .build();
    }

    private Map<String, String> expectedE2BData(ReportersComponentModel reporterModel) {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.2.r.1.1", reporterModel.getTitle());
        expectedData.put("C.2.r.1.2", reporterModel.getFirstName());
        expectedData.put("C.2.r.1.3", reporterModel.getMiddleName());
        expectedData.put("C.2.r.1.4", reporterModel.getLastName());
        expectedData.put("C.2.r.2.1", reporterModel.getOrganisation());
        expectedData.put("C.2.r.2.2",reporterModel.getDepartment());
        expectedData.put("C.2.r.2.3", reporterModel.getStreet());
        expectedData.put("C.2.r.2.4", reporterModel.getCity());
        expectedData.put("C.2.r.2.5", reporterModel.getStateOrProvince2());
        expectedData.put("C.2.r.2.6", reporterModel.getPostalCode());
        expectedData.put("C.2.r.2.7", reporterModel.getPhoneNumber());
        expectedData.put("C.2.r.3", reporterModel.getCountry().getLabelLocalized());
        expectedData.put("C.2.r.4", LocalizationUtils.translate(reporterModel.getQualification()));
        expectedData.put("C.2.r.5", LocalizationUtils.translate(reporterModel.getPrimaryReporter().toString()));
        return expectedData;
    }
}
