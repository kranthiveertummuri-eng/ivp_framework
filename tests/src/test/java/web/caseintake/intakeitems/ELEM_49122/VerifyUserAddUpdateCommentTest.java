package web.caseintake.intakeitems.ELEM_49122;

import domain.web.featuresimpl.caseintake.intakeitems.AddCommentToIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEmptyCommentOnIntake;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static helpers.SOQLHelpers.getIntakeComment;
import static org.testng.Assert.assertEquals;

public class VerifyUserAddUpdateCommentTest extends CIBaseWebTest {

    private final static String COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-50241")})
    @Description("Verify user is able to add and update comment to Intake record")
    @Test
    public void verifyUserAddUpdateCommentTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyEmptyCommentOnIntake(intakeItemModel))
                .add(new AddCommentToIntakeFeature(intakeItemModel, COMMENT))
                .trigger();

        assertEquals(getIntakeComment(intakeItemModel.getId()), COMMENT, "Comment is not added!");
    }
}