package web.caseintake.intakeitems;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyListViewColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.ALL;
import static data.enums.caseintake.ItemsCategory.ARCHIVED;


public class VerifyAllAndArchivedListViewTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-6290"), @TmsLink("ELEM-48267"), @TmsLink("ELEM-48268")})
    @Description("List view page All and Archived of the Intake Item object includes the appropriate columns")
    @Test
    public void verifyAllAndArchivedListViewTest() {
        InboxComponentModel inboxItemModel = getExpectedModel();
        add(new VerifyListViewColumnsFeature(inboxItemModel, ALL, getExpectedModel(), getAllColumns()))
                .add(new VerifyListViewColumnsFeature(inboxItemModel, ARCHIVED, getExpectedModel(), getArchivedColumns()))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .intakeItem("IT-0000000000001")
                .build();
    }

    private List<String> getAllColumns() {
        return List.of(
                "Intake Item #",
                "Owner Last Name",
                "Created Date",
                "Status");
    }

    private List<String> getArchivedColumns() {
        return List.of("Intake Item #",
                "Archived",
                "Source of Case",
                "Owner (Full Name)",
                "Created Date",
                "Date Archived",
                "Archive Justification",
                "Archive Justification Other");
    }
}