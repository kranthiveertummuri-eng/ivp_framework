package web.caseintake.intakeitems.ELEM_77405;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static data.enums.caseintake.StorageFileName.R2_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class GenerateE2BViewerAfterIntakeCreatingTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;
    private static final String MESSAGE = "Intake item is already created for selected record. Please generate E2B viewer from the intake preview screen.";

    @TmsLinks({@TmsLink("ELEM-77936")})
    @Description("E2B Multiple ICSR reports -> Intake Item created with extracted XML and E2B Viewer PDF file wasn't " +
            "generated in Inbox -> User is not able to generate E2B viewer from Inbox - notification is displayed")
    @Test(groups = {"ELEM-77936", "SanityV7", "Inbox", "Regression"})
    public void generateE2BViewerAfterIntakeCreatingTest() {
        File file = getUniqueE2bR2Form(R2_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .trigger();
        Selenide.sleep(20000);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "There should be only 2 intake records.");
        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> org.apache.commons.lang3.StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem());
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                org.apache.commons.lang3.StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
                org.apache.commons.lang3.StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_002.pdf")
        );
    }
}
