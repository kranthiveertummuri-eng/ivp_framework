package web.caseintake.intakeitems.ELEM_143467;


import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class ManualIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144605"), @TmsLink("ELEM-142610")})
    @Description("[U] Case Intake | Full IVP -True | Manual intake | Verify New Columns into invalid worklist in Case intake app")
    @Test(groups = {"ELEM-144605", "Regression", "Formal", "V7.2"})
    public void manualIntakeInvalidTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel, InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(intakeItemModel, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel.getIntakeItem(), "Invalid Justification", InboxInvalidReason.PATIENT_INFORMATION_MISSING.getName()))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel.getIntakeItem(), "Invalidated By", AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .trigger();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Invalidity Date",
                "Invalidated By",
                "Source of Case",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Invalid Justification",
                "Invalid Justification Other");
    }
}