package web.Technetium.CI.E2BViewer.V_8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bBpCanadaForm;
import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;

public class ELEM_179059_CI_VerifyTermHighlightedByTheReporterHealthCanada extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-179059")})
    @Description("CI | Health Canada | Verify 'Term Highlighted by the Reporter' (B.2.i.3) should be populated as per import mapping requirement")
    @Test(groups = {"ELEM-179059", "V8", "Sanity"})
    public void ELEM_179059_CI_VerifyTermHighlightedByTheReporterTest() {
        File sam1 = getUniqueE2bBpCanadaForm(ELEM_178477_SAM1.getName());
        File sam2 = getUniqueE2bBpCanadaForm(ELEM_178477_SAM2.getName());
        File sam3 = getUniqueE2bBpCanadaForm(ELEM_178477_SAM3.getName());
        File sam4 = getUniqueE2bBpCanadaForm(ELEM_178477_SAM4.getName());

        InboxComponentModel sam1Inbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(sam1);
        InboxComponentModel sam1Inbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(sam2);
        InboxComponentModel sam1Inbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(sam3);
        InboxComponentModel sam1Inbox4 = InboxItemsHelper.InboxItemCompute.createE2BInbox(sam4);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        //wait for document
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(sam1Inbox1, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        //Verify E2BPreview
        add(new VerifyE2BBoxPreviewerDataFeature(sam1Inbox1, getSDModel(sam1Inbox1), expectedE2BData1())).trigger();

        //Verify E2BPreview
        add(new VerifyE2BBoxPreviewerDataFeature(sam1Inbox2, getSDModel(sam1Inbox2), expectedE2BData2())).trigger();

        //Verify E2BPreview
        add(new VerifyE2BBoxPreviewerDataFeature(sam1Inbox3, getSDModel(sam1Inbox3), expectedE2BData3())).trigger();

        //Verify E2BPreview
        add(new VerifyE2BBoxPreviewerDataFeature(sam1Inbox4, getSDModel(sam1Inbox4), expectedE2BData4())).trigger();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName("Unredacted_"+StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put(B_2_I_3, YES_HIGHLIGHTED_BY_THE_REPORTER);
        return expectedData;
    }
    private Map<String, String> expectedE2BData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put(B_2_I_3, NO_NOT_HIGHLIGHTED_BY_THE_REPORTER);
        return expectedData;
    }
    private Map<String, String> expectedE2BData3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put(B_2_I_3, YES_HIGHLIGHTED_BY_THE_REPORTER);
        return expectedData;
    }
    private Map<String, String> expectedE2BData4() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put(B_2_I_3, NO_NOT_HIGHLIGHTED_BY_THE_REPORTER);
        return expectedData;
    }
}
