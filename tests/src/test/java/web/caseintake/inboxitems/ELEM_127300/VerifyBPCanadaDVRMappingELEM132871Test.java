package web.caseintake.inboxitems.ELEM_127300;

import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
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

import static utils.E2bFormUtil.getUniqueE2bBpCanadaForm;


public class VerifyBPCanadaDVRMappingELEM132871Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-132871")})
    @Description("CI | E2B | Health Canada (HC) | DVR Check | Validate DVR generation for A.2.3.1 , B.4.k.2.1 & B.4.k.2.2")
    @Test(groups = {"ELEM-132871","Regression","Formal"})
    public void verifyBPCanadaDVRMappingELEM132871Test() {
        File file1 = getUniqueE2bBpCanadaForm("ELEM-132871_CANADA1.xml");
        InboxComponentModel inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file1);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel1, AppUser.PDM_CI_CP_CA_USER.getName()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel1, getSDModel(inboxItemModel1), expectedDVRData1(), dvrModel1(), UserType.CI_CP_CA_USER))
                .trigger(AppUser.PDM_CI_CP_CA_USER);
        File file2 = getUniqueE2bBpCanadaForm("ELEM-132871_CANADA2.xml");
        InboxComponentModel inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel2, AppUser.PDM_CI_CP_CA_USER.getName()))
                .add(new OpenAndVerifyDVRReport(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData2(), dvrModel2(),UserType.CI_CP_CA_USER))
                .add(new OpenAndVerifyDVRReport(inboxItemModel2, getSDModel(inboxItemModel2), expectedDVRData3(), dvrModel3(), UserType.CI_CP_CA_USER))
                .triggerWithoutLogin();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-132871", pdfFile.getName());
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
        expectedData.put("B.4.k.2.1", "Field value exceeds the ICSR item's maximum field length of 70.Data is truncated.");
        expectedData.put("MEDICINALPRODUCT", "Field value exceeds the ICSR item's maximum field length of 70.Data is truncated.");
        expectedData.put("B.4.k.2.2", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        expectedData.put("ACTIVESUBSTANCENAME", "Field value exceeds the ICSR item's maximum field length of 100. Data is truncated.");
        return expectedData;
    }
    private Map<String, String> expectedDVRData2() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.2.1", "MEDICINALPRODUCT");
        return expectedData;
    }
    private Map<String, String> expectedDVRData3() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("A.2.3.1", "STUDYNAME");
        expectedData.put("STUDYNAME", "Value of mandatory element tag [STUDYNAME] is missing. Please provide correct value.");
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
                .isDataPresent(false)
                .isCloseReport(false)
                .build();
    }
    private DVRDto dvrModel3(){
        return DVRDto.builder()
                .isOpenReport(false)
                .isDataPresent(true)
                .isCloseReport(true)
                .build();
    }
}