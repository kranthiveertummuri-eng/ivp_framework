package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.EventHospitalizationsFields;
import domain.web.pageobjects.components.FullViewEditComponent;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;


public class HospitalizationFullViewEdit implements IHospitalizationFullViewEdit {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement hospitalName = parent.$$("label").findBy(text("Hospital Name")).parent().$x(".//input");
    private final SelenideElement cityName = parent.$$("label").findBy(text("City")).parent().$x(".//input");
    private final SelenideElement CountryName = parent.$$("label").findBy(text("Country")).parent().$x(".//input");
    private final SelenideElement stateName = parent.$$("label").findBy(text("State or Province")).parent().$x(".//input");
    private final SelenideElement hospitalStartDate = parent.$$("label").findBy(text("Hospitalization Start Date")).parent().$x(".//input");
    private final SelenideElement hospitalEndDate = parent.$$("label").findBy(text("Hospitalization End Date")).parent().$x(".//input");
    private final SelenideElement hospitalOngoing = parent.$$("label").findBy(text("Hospitalization Ongoing")).parent().$x(".//input");
    private final SelenideElement hospitalDuration = parent.$$("label").findBy(text("Hospitalization Duration")).parent().$x(".//input");
    private final SelenideElement hospitalUnit = parent.$$("label").findBy(text("Unit")).parent().$x(".//input");

    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(EventHospitalizationsFields.EVENT_HOSPITALIZATION_SOBJECT_NAME);

    @Override
    public IHospitalizationFullViewEdit clearHospitalName() {
        hospitalName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterHospitalName(String hosName) {
        hospitalName.shouldBe(enabled, Duration.ofSeconds(10)).setValue(hosName);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearcityName() {
        cityName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit entercityName(String city) {
        cityName.shouldBe(enabled, Duration.ofSeconds(10)).setValue(city);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearCountryName() {
        CountryName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterCountryName(String Country) {
        CountryName.shouldBe(enabled, Duration.ofSeconds(10)).setValue(Country);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearstateName() {
        stateName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterstateName(String state) {
        stateName.shouldBe(enabled, Duration.ofSeconds(10)).setValue(state);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearhospitalStartDate() {
        hospitalStartDate.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterhospitalStartDate(String startDate) {
        fullViewEditComponent.setValueToInputField(EventHospitalizationsFields.HOSPITALIZATION_START_DATE.getLabel(), startDate);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearhospitalEndDate() {
        hospitalEndDate.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterhospitalEndDate(String endDate) {
        fullViewEditComponent.setValueToInputField(EventHospitalizationsFields.HOSPITALIZATION_END_DATE.getLabel(), endDate);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit clearhospitalDuration() {
        hospitalDuration.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IHospitalizationFullViewEdit enterhospitalDuration(String duration) {
        hospitalDuration.shouldBe(enabled, Duration.ofSeconds(10)).setValue(duration);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }
}
