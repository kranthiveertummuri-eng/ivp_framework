package web.caseintake.intakeitems.ELEM_65288;

import domain.web.featuresimpl.caseintake.intakeitems.AddCommentToIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.PutIntakeOnHoldFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEmptyCommentOnIntake;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCommentValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyIntakeMultiLangCommentTest extends CIBaseWebTest {

    private String commentMoreThan20K = RandomString.make(1000);
    private String multiLangComment = "テストコメント";

    @TmsLinks({@TmsLink("ELEM-70437"), @TmsLink("ELEM-70440")})
    @Description("Case Intake -> Intake record = In Progress -> Verify that comment field supports multilang data type")
    @Test
    public void verifyIntakeMultiLangCommentTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new VerifyEmptyCommentOnIntake(intakeItemModel))
                .add(new AddCommentToIntakeFeature(intakeItemModel, commentMoreThan20K))
                .add(new VerifyIntakeCommentValueFeature(intakeItemModel, commentMoreThan20K, false))
                .add(new AddCommentToIntakeFeature(intakeItemModel, multiLangComment))
                .add(new VerifyIntakeCommentValueFeature(intakeItemModel, multiLangComment, false))
                .add(new PutIntakeOnHoldFeature(intakeItemModel))
                .add(new VerifyIntakeCommentValueFeature(intakeItemModel, multiLangComment, true))
                .trigger();
    }
}