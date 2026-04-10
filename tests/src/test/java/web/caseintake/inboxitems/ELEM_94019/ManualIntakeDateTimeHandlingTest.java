package web.caseintake.inboxitems.ELEM_94019;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.TableDateColumn;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyListViewRecordDateColumnValueFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class ManualIntakeDateTimeHandlingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-101855")})
    @Description("CI | Intake - Date/Time Handling : Verify display format for date/times (category 4) for IVP users")
    @Test(groups = {"Formal", "Regression", "Sanity", "DateTime", "Intake"}, enabled = false)
    public void manualIntakeDateTimeHandlingTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        String userTimezone = SOQLHelpers.getUserTimezoneByUsername(AppUser.US_GLOBAL_INTAKE_USER_1.getUsername());
        int secondsOffset = LocalDateTime.now().atZone(ZoneId.of(userTimezone)).getOffset().getTotalSeconds();

        intakeItemModel = SOQLHelpers.getIntakeById(intakeItemModel.getId(), UserType.STANDARD_USER);
        LocalDateTime expectedCreatedDate = intakeItemModel.getCreatedDate().plusSeconds(secondsOffset);
        LocalDateTime expectedLastModifiedDate = intakeItemModel.getLastModifiedDate().plusSeconds(secondsOffset);

        add(new SearchForIntakeFeature(intakeItemModel, ItemsCategory.POLONIUM_INTAKE_WORKLIST, true))
                .add(new VerifyListViewRecordDateColumnValueFeature(intakeItemModel.getIntakeItem(), TableDateColumn.CREATED_DATE, expectedCreatedDate))
                .add(new VerifyListViewRecordDateColumnValueFeature(intakeItemModel.getIntakeItem(), TableDateColumn.LAST_MODIFIED_DATE, expectedLastModifiedDate))
                .trigger();
    }
}
