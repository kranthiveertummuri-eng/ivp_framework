package web.caseintake.intakeitems.ELEM_142859;


import data.picklists.InboxInvalidReason;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeValidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.*;

public class ValidJustificationDropdownValuesTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-144603")})
    @Description("CI | Intake | Mark as Valid | Validate \"*Invalid Justification\" fields shows all the dropdown value")
    @Test(groups = {"ELEM-144603","Formal", "SanityV7", "V7.2"})
    public void validJustificationDropdownValuesTest() {
        InboxComponentModel intake1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intake1, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intake1, GENERAL, false))
                .add(new SearchForIntakeFeature(intake1, INVALID, true))
                .add(new MarkIntakeValidFeature(intake1, InboxValidReason.OTHER, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .add(new SearchForIntakeFeature(intake1, INVALID, false))
                .add(new SearchForIntakeFeature(intake1, GENERAL, true))
                .trigger();
        InboxComponentModel intake2 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intake2, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intake2, GENERAL, false))
                .add(new SearchForIntakeFeature(intake2, INVALID, true))
                .add(new MarkIntakeValidFeature(intake2, InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED,InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .add(new SearchForIntakeFeature(intake2, INVALID, false))
                .add(new SearchForIntakeFeature(intake2, GENERAL, true))
                .triggerWithoutLogin();
    }
}