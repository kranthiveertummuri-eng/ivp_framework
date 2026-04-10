package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class VaccineEventInformationOverlay implements IVaccineEventInformationOverlay {
    SelenideElement parent = $$x(".//h2").find(ownText("Vaccine Event Information")).closest(".slds-modal__container"),
            eventMedraPT = parent.$x(".//label[text()='"+ UIStrings.EVENT_MED_DRA_PT +"']").parent().$x(".//input"),
            visitToDoctorOffice = parent.$x(".//label//span[text()=\"" + UIStrings.VISIT_TO_DOCTOR_OFFICE + "\"]/..//following-sibling::div//input"),
            visitToEmergencyRoom = parent.$x(".//label//span[text()='" + UIStrings.VISIT_TO_EMERGENCY_ROOM + "']/..//following-sibling::div//input"),
            saveButton = $x("//div[contains(@class,'modal-body')] //*[text()='"+LocalizationUtils.translate(UIStrings.SAVE)+"']"),
            recovered = parent.$x(".//button[contains(@name, 'Recovered')]"),
            hospitalizationDuration = parent.$x(".//button[contains(@name, 'Hospitalization_Duration')]");
    @Override
    public IVaccineEventInformationOverlay fillEventMedraPT(String event) {
        eventMedraPT.shouldBe(visible, TimeUtils.TIMEOUT_XL).sendKeys(event);
        SeleniumUtils.selectFirstItemFromDropDown();
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay checkVisitToDoctorOffice() {
        visitToDoctorOffice.shouldBe(enabled, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay checkVisitToEmergencyRoom() {
        visitToEmergencyRoom.shouldBe(enabled, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay selectRecovered(String value) {
        recovered.shouldBe(enabled).execute(jsClick());
        $x(String.format("//span[text()= '%s']", value)).shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay selectHospitalizationDuration(String value) {
        hospitalizationDuration.shouldBe(enabled).execute(jsClick());
        $x(String.format("//span[text()= '%s']", value)).shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
    @Override
    public IVaccineEventInformationOverlay save() {
        saveButton.shouldBe(enabled,Duration.ofSeconds(20)).execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getVaccineEventInformationOverlay();
    }
}