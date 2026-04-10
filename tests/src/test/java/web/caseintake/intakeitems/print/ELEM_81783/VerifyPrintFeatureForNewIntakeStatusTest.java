package web.caseintake.intakeitems.print.ELEM_81783;

import data.enums.caseintake.ItemStatus;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateIntakeStatusViaApiFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsDisplayedFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.PRINT;

public class VerifyPrintFeatureForNewIntakeStatusTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-82983")})
    @Description("CI | Print Intake Feature | Intake page layout with Status = 'New' -> Multifunctional button -> \"Print\" button is not displayed in the options list")
    @Test(groups = {"ELEM-82983", "Sanity", "SanityV7", "IntakePrint"})
    public void verifyPrintFeatureForNewIntakeStatusTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new UpdateIntakeStatusViaApiFeature(intake, ItemStatus.NEW))
                .add(new VerifyIntakeButtonsDisplayedFeature(intake, List.of(PRINT), false))
                .trigger();
    }
}
