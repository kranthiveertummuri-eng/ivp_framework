package web.caseintake.intakeitems.ELEM_144471;

import data.picklists.InboxInvalidReason;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import data.enums.AppUser;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class ELEM_144471_verifyIntakeRecordUpdatedToValidFromInvalidStatusCreatedManually extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-144471")})
    @Description("CI | Mark Intake as Valid | Intake record is updated to Valid from Invalid status (Intake created manually)")
    @Test(groups = {"ELEM-144471", "Formal", "V7.2"})
    public void ELEM_144471_verifyIntakeRecordUpdatedToValidFromInvalidStatusCreatedManually() {
             inboxItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(inboxItemModel, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(inboxItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(inboxItemModel, INVALID, true))
                .add(new MarkIntakeValidFeature(inboxItemModel, InboxValidReason.OTHER, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .add(new SearchForIntakeFeature(inboxItemModel, INVALID, false))
                .add(new SearchForIntakeFeature(inboxItemModel, GENERAL, true))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList()))
                .add(new VerifyIntakeHeaderFeature(IntakeValues()))
                .trigger();
    }

    private InboxComponentModel IntakeValues() {
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .intakeItem(inboxItemModel.getIntakeItem())
                .build();
    }

    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Assignee",
                "Source of Case",
                "Status",
                "E2B Form Type",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Valid Justification",
                "Valid Justification Other");
    }
}