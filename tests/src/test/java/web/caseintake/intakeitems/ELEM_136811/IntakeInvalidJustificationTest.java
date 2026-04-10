package web.caseintake.intakeitems.ELEM_136811;


import data.picklists.InboxInvalidReason;
import data.constans.UIStrings;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeAsInvalidOtherFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.INVALID;

public class IntakeInvalidJustificationTest extends CIBaseWebTest {

    private final static String COMMENT = RandomString.make(10);

    @TmsLinks({@TmsLink("ELEM-137332"), @TmsLink("ELEM-137342")})
    @Description("CI | Intake Invalid Justification | Mark Intake as invalid")
    @Test(groups = {"ELEM-137332", "ELEM-137342", "SmokeV7"})
    public void intakeInvalidJustificationTest() {
        InboxComponentModel intakeItemModel1 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel1, InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intakeItemModel1, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel1.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.PATIENT_INFORMATION_MISSING.getName()))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .trigger();
        InboxComponentModel intakeItemModel2 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel2, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intakeItemModel2, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel2.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.EVENT_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel3 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel3, InboxInvalidReason.INVALID_LIT_META_ANALYSIS))
                .add(new SearchForIntakeFeature(intakeItemModel3, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel3.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.INVALID_LIT_META_ANALYSIS.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel4 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel4, InboxInvalidReason.COMPOUNDED_NON_VALID))
                .add(new SearchForIntakeFeature(intakeItemModel4, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel4.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.COMPOUNDED_NON_VALID.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel5 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel5, InboxInvalidReason.DEVICE_VAR_LICENSED))
                .add(new SearchForIntakeFeature(intakeItemModel5, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel5.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.DEVICE_VAR_LICENSED.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel6 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel6, InboxInvalidReason.NO_AE_W_SPECIAL_SITUATION))
                .add(new SearchForIntakeFeature(intakeItemModel6, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel6.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NO_AE_W_SPECIAL_SITUATION.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel7 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel7, InboxInvalidReason.NO_AUTHOR))
                .add(new SearchForIntakeFeature(intakeItemModel7, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel7.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NO_AUTHOR.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel8 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel8, InboxInvalidReason.NO_COMPANY_PRODUCT_SIGNAL))
                .add(new SearchForIntakeFeature(intakeItemModel8, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel8.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NO_COMPANY_PRODUCT_SIGNAL.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel11 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel11, InboxInvalidReason.REPORTER_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intakeItemModel11, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel11.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.REPORTER_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel intakeItemModel12 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel12, InboxInvalidReason.SUSPECT_PRODUCT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intakeItemModel12, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel12.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.SUSPECT_PRODUCT_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox13 = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeAsInvalidOtherFeature(globalInbox13, COMMENT))
                .add(new SearchForIntakeFeature(globalInbox13, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox13.getIntakeItem(), UIStrings.JUSTIFICATION, COMMENT))
                .triggerWithoutLogin();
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
                UIStrings.JUSTIFICATION);
    }
}