package domain.web.pageobjects.overlays.submissions;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.SubmissionsReportFormDto;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.ISubmissionsPage;
import utils.JavaScriptFunction;

import java.util.Objects;

public class SubmissionsSchedulerOverlay implements ISubmissionsSchedulerOverlay {

    private SelenideElement parent = Selenide.$x("//div[contains(@class, 'slds-modal__container')][.//h1[text() = 'Submissions Scheduler']]");
    private OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public ISubmissionsSchedulerOverlay fillAllFields(SubmissionsReportFormDto submissionsReportFormDto) {
        JavaScriptFunction.waitForHTML();
        if (Objects.nonNull(submissionsReportFormDto.getReportingDestination())) {
            overlaysComponent.setExactValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.REPORTING_DESTINATION__REPORT_SCHEDULING__DETAILS.getLocalizedLabel(), submissionsReportFormDto.getReportingDestination());
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }
        if (Objects.nonNull(submissionsReportFormDto.getReportForm())) {
            overlaysComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.REPORT_FORM__REPORT_SCHEDULING__DETAILS.getLocalizedLabel(), submissionsReportFormDto.getReportForm());
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }
        if (Objects.nonNull(submissionsReportFormDto.getProduct())) {
            overlaysComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.PRODUCT__REPORT_SCHEDULING__DETAILS.getLocalizedLabel(), submissionsReportFormDto.getProduct());
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }
        if (Objects.nonNull(submissionsReportFormDto.getLicenseNameCountryRegionNumberCategory())) {
            overlaysComponent.setValueToSelectField(UIStrings.LICENSE_NAME_COUNTRYREGION_NUMBER_CATEGORY__REPORT_SCHEDULING__DETAILS, submissionsReportFormDto.getLicenseNameCountryRegionNumberCategory());
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }else {
            SubmissionsPageFactory
                    .getWrappedReportOverlay()
                            .selectLicenseByIndex(1);
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }

        if (Objects.nonNull(submissionsReportFormDto.getReportTimeline())) {
            overlaysComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.REPORT_TIMELINE__REPORT_SCHEDULING__DETAILS.getLocalizedLabel(), submissionsReportFormDto.getReportTimeline());
            UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        }
        return SubmissionsPageFactory.getSubmissionsSchedulerOverlay();
    }

    @Override
    public ISubmissionsPage clickSave() {
        overlaysComponent.clickButton(Button.SAVE_AND_NEW.getName());
        overlaysComponent.clickOnCloseThisWindowButton();
        return SubmissionsPageFactory.getSubmissionsPage();
    }

}
