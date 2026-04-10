package web.caseintake.intakeitems.ELEM_151695;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.sobjectfields.IntakeFields;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCreatedIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpDVCFeature;
import domain.web.featuresimpl.chromium.VerifyWarningsForFieldsOnCaseFullViewPageFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import web.caseintake.CIBaseWebTest;

import java.util.Map;

public class ManualIntakeDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-158105")})
    @Description("CI | Manual Intake | Verify DVC'S after Intake Item UI simplification")
    @Test(groups = {"ELEM-158105", "SanityV8", "Formal"})
    public void manualIntakeDVCTest() {
        add(new VerifyCreatedIntakeManuallyFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new VerifyInitialFollowUpDVCFeature(intake, getInitialFollowUpErrorModel(), true))
                .add(new VerifyWarningsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedWarnings()))
                .triggerWithoutLogin();
    }
    private InitialFollowUpComponentModel getInitialFollowUpErrorModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(UIStrings.CENTRAL_RECEIPT_DATE_IS_BEFORE_THE_LOCAL_RECEIPT_DATE)
                .localReceiptDate(UIStrings.CENTRAL_RECEIPT_DATE_IS_BEFORE_THE_LOCAL_RECEIPT_DATE)
                .build();
    }
    private Map<String, String> fieldLabelsAndExpectedWarnings() {
        return Map.of(
                LocalizationUtils.translate(IntakeFields.CASE_TYPE.getLabel()), UIStrings.CASE_TYPE_IS_MISSING,
                LocalizationUtils.translate(IntakeFields.CASE_CATEGORY.getLabel()), UIStrings.CASE_CATEGORY_IS_MISSING
        );
    }
}