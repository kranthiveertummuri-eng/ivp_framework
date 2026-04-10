package web.caseintake.intakeitems.buttonavailability;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeAsInvalidOtherFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCsrFormEditableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsEnabledFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIsTranslationRequiredCheckboxEnabledFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.UPLOAD;
import static data.enums.caseintake.ItemStatus.INVALID;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class MarkAsInvalidIntakeTest extends CIBaseWebTest {
    private InboxComponentModel intake;

    @TmsLinks({@TmsLink("ELEM-10922"), @TmsLink("ELEM-10924"), @TmsLink("ELEM-10925"),
            @TmsLink("ELEM-18721"), @TmsLink("ELEM-29584"), @TmsLink("ELEM-29579")})
    @Description("Verify mark intake as Invalid")
    @Test
    public void verifyMarkAsInvalidIntakeTest() {
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        intake = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        add(new MarkIntakeAsInvalidOtherFeature(intake))
                .add(new VerifyIntakeButtonsEnabledFeature(getExpectedIntakeModel(), getDisabledButtons(), false))
                .add(new VerifyIsTranslationRequiredCheckboxEnabledFeature(getExpectedIntakeModel(), List.of(sdDto), false))
                .add(new VerifyCsrFormEditableFeature(getExpectedIntakeModel(), false))
                .trigger();
    }

    private InboxComponentModel getExpectedIntakeModel() {
        return InboxComponentModel.builder()
                .itemStatus(INVALID)
                .build()
                .editOf(intake);
    }

    private List<Button> getDisabledButtons() {
        return List.of(UPLOAD);
    }
}