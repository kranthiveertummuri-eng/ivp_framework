package web.caseintake.inboxitems.ELEM_127285;

import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.OpenAndVerifyDVRReport;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bHaSwissMedicForm;


public class VerifyHaSwissMedicDVRMappingELEM132870Test extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-132870")})
    @Description("CI | E2B | HA SwissMedic | DVR Check | Validate DVR generation for A.2.3.1 , B.4.k.2.2 , B.4.k.18 , B.4.k.18.2 & B.1.2.2a")
    @Test(groups = {"ELEM-132870", "Regression","Formal","SmokeV7"})
    public void verifyHaSwissMedicDVRMappingELEM132870Test() {
        File file = getUniqueE2bHaSwissMedicForm("ELEM-132870_SwissMedic1.xml");
        InboxComponentModel inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE))
                .add(new NavigateToInbox_Impl(inboxItemModel1.getId())).trigger();
                add(new OpenAndVerifyDVRReport(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData1(), dvrModel1()))
                        .add(new OpenAndVerifyDVRReport(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData2(), dvrModel2()))
                .trigger();
        File file2 = getUniqueE2bHaSwissMedicForm("ELEM-132870_SwissMedic2.xml");
        InboxComponentModel inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new NavigateToInbox_Impl(inboxItemModel2.getId())).trigger();
                add(new OpenAndVerifyDVRReport(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData3(), dvrModel3()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-132870", pdfFile.getName());
        }
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast("Unredacted_"+inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }
    private Map<String, String> expectedDVRData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("A.2.3.1", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("STUDYNAME", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("B.1.2.2a", "Field value exceeds the ICSR item's maximum field length of 5.");
        expectedData.put("PATIENTONSETAGE", "Field value exceeds the ICSR item's maximum field length of 5.");
        expectedData.put("B.4.k.2.2", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("ACTIVESUBSTANCENAME", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        return expectedData;
    }
    private Map<String, String> expectedDVRData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.18.2", "DRUGASSESSMENTSOURCE");
        return expectedData;
    }
    private Map<String, String> expectedDVRData3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("A.2.3.1", "STUDYNAME");
        return expectedData;
    }
    private Map<String, String> expectedDVRData4() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.18", "DRUGREACTIONRELATEDNESS");
        return expectedData;
    }
    private DVRDto dvrModel1(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(false)
                .build();
    }
    private DVRDto dvrModel2(){
        return DVRDto.builder()
                .isOpenReport(false)
                .isDataPresent(false)
                .isCloseReport(true)
                .build();
    }
    private DVRDto dvrModel3(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }
    private DVRDto dvrModel4(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(false)
                .isCloseReport(true)
                .build();
    }
}
