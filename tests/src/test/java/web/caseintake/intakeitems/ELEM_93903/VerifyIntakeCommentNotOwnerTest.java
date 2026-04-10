package web.caseintake.intakeitems.ELEM_93903;

import data.enums.AppUser;
import data.enums.caseintake.Button;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.AddCommentToIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.COMMENT;

public class VerifyIntakeCommentNotOwnerTest extends CIBaseWebTest {

    private static final String COMMENT_TEXT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-94415")})
    @Description("Intake || Comment || Logged in User is NOT the Owner")
    @Test (groups = {"V6"})
    public void verifyIntakeCommentNotOwnerTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new AddCommentToIntakeFeature(intakeItemModel, COMMENT_TEXT))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeButtonsDisplayedFeature(intakeItemModel, getHiddenButtons(), false))
                .trigger();
    }

    private List<Button> getHiddenButtons() {
        return List.of(COMMENT);
    }
}