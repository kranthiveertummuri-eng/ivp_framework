package web.caseintake.inboxitems.ELEM_94019;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.TableDateColumn;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxSDCreatedDateFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeSDCreatedDateFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyListViewRecordDateColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class E2BR2DateTimeHandlingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-101834")})
    @Description("CI | E2B R2 - Date/Time Handling : Verify display format for date/times (category 4) for IVP users")
    @Test(groups = {"Formal", "Regression", "Sanity", "DateTime", "E2B"}, enabled = false)
    public void e2BR2DateTimeHandlingTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        inboxItemModel = SOQLHelpers.getInboxById(inboxItemModel.getId(), UserType.STANDARD_USER);
        String userTimezone = SOQLHelpers.getUserTimezoneByUsername(AppUser.US_GLOBAL_INTAKE_USER_1.getUsername());
        int secondsOffset = LocalDateTime.now().atZone(ZoneId.of(userTimezone)).getOffset().getTotalSeconds();

        LocalDateTime expectedCreatedDate = inboxItemModel.getCreatedDate().plusSeconds(secondsOffset);
        LocalDateTime expectedLastModifiedDate = inboxItemModel.getLastModifiedDate().plusSeconds(secondsOffset);

        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.POLONIUM_INBOX_WORKLIST, true))
                .add(new VerifyListViewRecordDateColumnValueFeature(inboxItemModel.getInboxItem(), TableDateColumn.CREATED_DATE, expectedCreatedDate))
                .add(new VerifyListViewRecordDateColumnValueFeature(inboxItemModel.getInboxItem(), TableDateColumn.LAST_MODIFIED_DATE, expectedLastModifiedDate))
                .trigger();

        List<SDDto> sourceDocuments = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        SDDto inboxSDDto = sourceDocuments.get(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        LocalDateTime expectedInboxSDCreatedDate = LocalDateTime.parse(inboxSDDto.getCreatedDate(), formatter).plusSeconds(secondsOffset);

        add(new VerifyInboxSDCreatedDateFeature(inboxItemModel, inboxSDDto, expectedInboxSDCreatedDate))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .triggerWithoutLogin();

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        SDDto intakeSDDto = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER)
                .stream()
                .filter(sd -> sd.getDocumentStatus().equals("Extracted"))
                .filter(sd -> sd.getStorageFileType().equals("XML"))
                .findFirst()
                .orElseThrow();
        LocalDateTime expectedIntakeSDCreatedDate = LocalDateTime.parse(intakeSDDto.getCreatedDate(), formatter).plusSeconds(secondsOffset);
        add(new VerifyIntakeSDCreatedDateFeature(intake, getSDModelIntake(intakeSDDto.getFileName()), expectedIntakeSDCreatedDate))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private SDDto getSDModelIntake(String fileName) {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(fileName)
                .build();
    }
}
