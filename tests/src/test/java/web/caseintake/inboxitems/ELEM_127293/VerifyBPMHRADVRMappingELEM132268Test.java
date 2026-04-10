package web.caseintake.inboxitems.ELEM_127293;

import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.OpenAndVerifyDVRReport;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bBpMHRAForm;


public class VerifyBPMHRADVRMappingELEM132268Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-132268")})
    @Description("CI | E2B | HA MHRA | DVR Check | Validate DVR generation for A.2.3.1 ,B.4.k.18 & B.1.2.2a")
    @Test(groups = {"ELEM-132268","Regression","Formal"})
    public void verifyBPMHRADVRMappingELEM132268Test() {
        File file1 = getUniqueE2bBpMHRAForm("ELEM-132268_MHRA1.xml");
        InboxComponentModel inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file1);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData1(), dvrModel1()))
                .trigger();
        File file2 = getUniqueE2bBpMHRAForm("ELEM-132268_MHRA2.xml");
        InboxComponentModel inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData2(), dvrModel2()))
                .triggerWithoutLogin();
        File file3 = getUniqueE2bBpMHRAForm("ELEM-132268_MHRA3.xml");
        InboxComponentModel inboxItemModel3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file3);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel3, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel3, getSDModel(inboxItemModel3), expectedDVRData3(),dvrModel3()))
                .triggerWithoutLogin();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-132268", pdfFile.getName());
        }
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
               .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }
    private Map<String, String> expectedDVRData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("A.2.3.1", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("STUDYNAME", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("B.1.2.2a", "Field value exceeds the ICSR item's maximum field length of 5.");
        expectedData.put("PATIENTONSETAGE", "Field value exceeds the ICSR item's maximum field length of 5.");
        return expectedData;
    }
    private Map<String, String> expectedDVRData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("A.2.3.1", "STUDYNAME");
        expectedData.put("STUDYNAME", "Value of mandatory element tag [STUDYNAME] is missing. Please provide correct value.");
        return expectedData;
    }
    private Map<String, String> expectedDVRData3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.18", "DRUGREACTIONRELATEDNESS");
        return expectedData;
    }
    private DVRDto dvrModel1(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }
    private DVRDto dvrModel2(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }
    private DVRDto dvrModel3(){
        return DVRDto.builder()
                .isOpenReport(true)
                .isDataPresent(false)
                .isCloseReport(true)
                .build();
    }
}
