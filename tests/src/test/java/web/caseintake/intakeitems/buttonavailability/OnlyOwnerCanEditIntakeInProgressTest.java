package web.caseintake.intakeitems.buttonavailability;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.Button;
import data.enums.caseintake.ItemStatus;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCsrFormEditableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsDisplayedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIsTranslationRequiredCheckboxEnabledFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseintake.Button.DUPLICATE_SEARCH;
import static data.enums.caseintake.Button.UPLOAD;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class OnlyOwnerCanEditIntakeInProgressTest extends NoLoginWebTest {

    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-18725"), @TmsLink("ELEM-29588"), @TmsLink("ELEM-29585"), @TmsLink("ELEM-29581")})
    @Description("Intake Item Status = In progress -> Intake Owner != current Safety User -> " +
            "User should not have ability to edit and save fields on Intake form")
    @Test
    public void verifyOnlyOwnerEditInProgressIntakeTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE))
                .add(new VerifyIntakeHeaderFeature(getExpectedModel()))
                .add(new VerifyIntakeButtonsDisplayedFeature(intakeItemModel, getButtons(), false))
                .add(new VerifyIsTranslationRequiredCheckboxEnabledFeature(intakeItemModel, List.of(sdDto), false))
                .add(new VerifyCsrFormEditableFeature(intakeItemModel, false))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .build()
                .editOf(intakeItemModel);
    }

    private List<Button> getButtons() {
        return List.of(DUPLICATE_SEARCH, UPLOAD);
    }
}