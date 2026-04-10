package web.Technetium.Japan.InboxItem;

import data.enums.AppUser;
import data.enums.DvrMessages.PMDA.PMDADvr;
import data.enums.InterfaceLanguage;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.japan.caseintake.inboxitem.VerifyDVRReportFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.DVRDto;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import java.util.HashMap;
import java.util.Map;




public class ELEM_155990_VerifyPMDADataVerificationReport extends CIBaseWebTest {

    InboxComponentModel inboxItemModel1, inboxItemModel2, inboxItemModel3, inboxItemModel4;
    @TmsLinks({@TmsLink("ELEM-155990")})
    @Description("E2B R3 PMDA Incoming | Data Verification Report Verification for Warnings")
    @Test(groups = {"ELEM-155990", "V7", "Japan", "CI"})
    public void ELEM_155990_VerifyPMDADataVerificationReport() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        inboxItemModel1 = InboxItemsHelper.InboxItem.createPMDAInboxRecord("PMDA DVR 1.xml");
        inboxItemModel2 = InboxItemsHelper.InboxItem.createPMDAInboxRecord("PMDA DVR 3.xml");
        inboxItemModel3 = InboxItemsHelper.InboxItem.createPMDAInboxRecord("PMDA DVR 4.xml");

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel1, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                        .add(new VerifyDVRReportFeature(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData1(), dvrModel1(), UserType.JP_USER))
                        .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel2, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyDVRReportFeature(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData2(), dvrModel1(), UserType.JP_USER))
                .triggerWithoutLogin();

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel3, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new VerifyDVRReportFeature(inboxItemModel3, getSDModel(inboxItemModel3), expectedDVRData3(), dvrModel1(), UserType.JP_USER))
                .triggerWithoutLogin();

    }

    private DVRDto dvrModel1(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(LocalizationUtils.translate("Extracted"))
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }

    private Map<String, String> expectedDVRData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("C.1.1", PMDADvr.C_1_1_Warning1.getName());
        expectedData.put("C.2.r.1.1",  PMDADvr.C_2_R_1_1_Warning1.getName());
        expectedData.put("C.2.r.1.2",  PMDADvr.C_2_R_1_2_Warning1.getName());
        expectedData.put("C.2.r.1.3",  PMDADvr.C_2_R_1_3_Warning1.getName());
        expectedData.put("C.2.r.1.4",  PMDADvr.C_2_R_1_4_Warning1.getName());
        expectedData.put("C.2.r.2.1",  PMDADvr.C_2_R_2_1_Warning1.getName());
        expectedData.put("C.2.r.2.2",  PMDADvr.C_2_R_2_2_Warning1.getName());
        expectedData.put("C.2.r.2.3",  PMDADvr.C_2_R_2_3_Warning1.getName());
        expectedData.put("C.2.r.2.4",  PMDADvr.C_2_R_2_4_Warning1.getName());
        expectedData.put("C.2.r.2.5",  PMDADvr.C_2_R_2_5_Warning1.getName());
        expectedData.put("C.2.r.2.6",  PMDADvr.C_2_R_2_6_Warning1.getName());
        expectedData.put("C.2.r.2.7",  PMDADvr.C_2_R_2_7_Warning1.getName());
        expectedData.put("D.2.2.1b",  PMDADvr.D_2_2_1B_Warning1.getName());
        expectedData.put("D.2.3",  PMDADvr.D_2_3_Warning.getName());
//        expectedData.put("D.10.2.1",  PMDADvr.D_10_2_1_Warning.getName());
        expectedData.put("D.10.7.1.r.3",  PMDADvr.D_10_7_1_R_3_Warning.getName());
        expectedData.put("F.r.3.4",  PMDADvr.F_R_3_4_Warning1.getName());
        expectedData.put("G.k.8",  PMDADvr.G_K_8_Warning.getName());
        expectedData.put("J2.2.1",  PMDADvr.J2_2_1_Warning.getName());
//        expectedData.put("F.r.3.4", "F.r.2.1(検査名（自由記載）) または (F.r.2.2a(検査名のMedDRAバージョン)およ びF.r.2.2b(検査名（MedDRAコード）)が入 力されていて、F.r.3.1(検査結果（コード ）)およびF.r.3.2(検査結果（値/限定子 ）)およびF.r.3.3(検査結果（単位）)が空 欄の場合、F.r.3.4(検査結果に関する非構");
        return expectedData;
    }

    private Map<String, String> expectedDVRData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("G.k.1",  PMDADvr.G_K_1_Error1.getName());
        expectedData.put("J2.4.k",  PMDADvr.J2_4_K_Error2.getName());
        return expectedData;
    }

    private Map<String, String> expectedDVRData3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("G.k.4.r.10.2a",  PMDADvr.G_K_4_R_10_2A_Warning1.getName());
        return expectedData;
    }
}
