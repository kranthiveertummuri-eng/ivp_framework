package web.caseintake.japan.ELEM_155760;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.SendersInformationComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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

public class R3PMDAJapanE2BReport_SectionC3 extends NoLoginWebTest {

    private InboxComponentModel inbox;
    private E2BR3 r3;

    @TmsLinks({@TmsLink("ELEM-106681")})
    @Description("E2B R3 PMDA | Verify data is mapped and populated correctly for all fields under section C.3")
    @Test(groups = {"JAPAN", "ELEM-106681"})
    public void R3PMDAJapanE2BReport_SectionC3Test() {
        r3 = E2BXmlDeserializer.deserializeR3Xml(new File("src/test/resources/I-r3-PMDA_encoded_C.3.xml"));
        File file = getUniqueE2bR3PMDAForm("I-r3-PMDA_encoded_C.3.xml");
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        System.out.println("Inbox Number : "+ inbox.getInboxItem());
        SendersInformationComponentModel senderModel = IntakeModelsFromE2BR3DataProvider.getSenderInformationFromE2BR3(r3);
        System.out.println(senderModel);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inbox, getSDModel(), expectedE2BData(senderModel)))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(LocalizationUtils.translate(DocumentExtractionStatusCIIB.EXTRACTED.getName()))
                .build();
    }

    private Map<String, String> expectedE2BData(SendersInformationComponentModel senderModel) {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.3.1", senderModel.getSenderType());
        expectedData.put("C.3.2", "PTY-PMDA-SENDER");
        expectedData.put("C.3.3.1", "安全部門");
        expectedData.put("C.3.3.2", senderModel.getSenderTitle());
        expectedData.put("C.3.3.3", senderModel.getSenderGivenName());
        expectedData.put("C.3.3.4", senderModel.getSenderMiddleName());
        expectedData.put("C.3.3.5", senderModel.getSenderFamilyName());
        expectedData.put("C.3.4.1", senderModel.getSenderStreetAddress());
        expectedData.put("C.3.4.2",senderModel.getSenderCity());
        expectedData.put("C.3.4.3",senderModel.getSenderState());
        expectedData.put("C.3.4.4",senderModel.getSenderPostCode());
        expectedData.put("C.3.4.5","JP");
        expectedData.put("C.3.4.6",senderModel.getSenderTelephone().substring(senderModel.getSenderTelephone().indexOf(":")+1));
        expectedData.put("C.3.4.7",senderModel.getSenderFax().substring(senderModel.getSenderFax().indexOf(":")+1));
        expectedData.put("C.3.4.8",senderModel.getSenderEmailAddress().substring(senderModel.getSenderEmailAddress().indexOf(":")+1));
        return expectedData;
    }
}
