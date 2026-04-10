package web.caseintake.inboxitems.ELEM_115912;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static data.enums.caseintake.StorageFileName.R2_EMA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;

public class GenerateMultipleR2EMAICSRTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-116031")})
    @Description("Inbox | R2 EMA | Multiple ICSR | Intake items created with extracted XML file")
    @Test(groups = {"ELEM-116031", "SanityV7", "R2EMA", "Intake"})
    public void generateMultipleR2EMAICSRTest() {
        File file = getUniqueE2bR2EmaNewForm(R2_EMA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        Selenide.sleep(30000);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "There should be only 2 intake records.");
        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem());
    }

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_002.pdf")
        );
    }

}
