package web.caseintake.inboxitems.ELEM_127293;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static helpers.EnvironmentHelper.ENV;
import static utils.E2bFormUtil.getUniqueE2bBpMHRAForm;


public class VerifyBPMHRAM1MappingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-131087")})
    @Description("CI | E2B | HA MHRA | Validate Mapping of M.1")
    @Test(groups = {"ELEM-131087","Regression","Formal"})
    public void verifyBPMHRAM1MappingTest() {
        File file = getUniqueE2bBpMHRAForm("BP-MHRA.xml");
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), expectedE2BData()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-131087", pdfFile.getName());
        }
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("M.1.1", "case safety report");
        expectedData.put("M.1.2", "2.1");
        expectedData.put("M.1.3", "2.0");
        expectedData.put("M.1.4", "#");
        expectedData.put("M.1.5", ENV.getBpMhraSender());
        expectedData.put("M.1.6", ENV.getBpMhraReceiver());
        expectedData.put("M.1.7b", "#");
        return expectedData;
    }
}
