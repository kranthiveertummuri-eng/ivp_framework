package web.caseintake.japan.ELEM_145403;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.dto.SDDto;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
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
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;

public class R3PMDAJapanE2BReport_SectionEi extends NoLoginWebTest {

    private InboxComponentModel inbox;
    private E2BR3 r3;

    @TmsLinks({@TmsLink("ELEM-114133")})
    @Description("E2B R3 PMDA | Verify data is mapped and populated correctly for all fields under section E.i.1, E.i.2")
    @Test(groups = {"JAPAN", "ELEM-114133"})
    public void R3PMDAJapanE2BReport_SectionEiTest() {
        r3 = E2BXmlDeserializer.deserializeR3Xml(new File("src/test/resources/I-r3-PMDA_encoded_e.i.1_e.i.2.xml"));
        File file = getUniqueE2bR3PMDAForm("I-r3-PMDA_encoded_e.i.1_e.i.2.xml");
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        System.out.println("Inbox Number : " + inbox.getInboxItem());
        EventComponentModel eventModel = IntakeModelsFromE2BR3DataProvider.getEventSection_E_i_FromE2BR3(r3);
        System.out.println(eventModel);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inbox, getSDModel(), expectedE2BData(eventModel)))
                .trigger();

        IntakeComponentModel intakeModel = SOQLHelpers.getIntakeModelByInboxId(inbox.getId(), UserType.JP_USER);

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                .add(new VerifyEventAllFieldsFeature(List.of(eventModel)))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(LocalizationUtils.translate(DocumentExtractionStatusCIIB.EXTRACTED.getName()))
                .build();
    }

    private Map<String, String> expectedE2BData(EventComponentModel eventModel) {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("E.i.1.1a",eventModel.getEventAsReportedInNativeLanguage());
        expectedData.put("E.i.1.1b", LocalizationUtils.translate(eventModel.getNativeLanguage()));
        expectedData.put("E.i.1.2", eventModel.getEventAsReported());
        expectedData.put("E.i.2.1b",LocalizationUtils.translate(eventModel.getMeddraCodeValue()));
        return expectedData;
    }
}
