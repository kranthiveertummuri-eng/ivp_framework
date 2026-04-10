package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.picklists.ProductIndicatorSnowflake;
import data.picklists.ProductTypeSnowflake;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.EnumUtil;
import utils.SeleniumUtils;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static data.enums.caseintake.Elements.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class ProductOverlay implements IProductOverlay {

    private final SelenideElement parent = $$("h1").find(or("header", exactText("New Product"), exactText("Edit Product"))).closest(".modal-container"),
            cancelButton = parent.$$("button").find(attribute("title",CANCEL.getName())),
            saveButton = parent.$$("button").find(Condition.attribute("title", "Save")),
            productIndicator = parent.$x(".//label[text()='Product Indicator']").parent().$x(".//button"),
            productIdentifier = parent.$x(".//label[text()='Product Identifier']").parent().$x(".//button//span"),
            productType = parent.$x(".//label[text()='Product Type']/following-sibling::div//button"),
            productNameAsReported = parent.$x(".//label[text()='Product Name As Reported']").parent().$x(".//input"),
            productName = parent.$x(".//label[text()='Product Name']").parent().$x(".//input"),
            genericName = parent.$x(".//label[text()='Generic Name']").parent().$x(".//textarea"),
            cpdBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "Company Product Browser")),
            responsiblePhysician = parent.$$x(".//input[@type='text' and contains(@name, 'Responsible_Physician')]").find(visible),
            whoDrugBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "WHODrug Browser")),
            firstDose = parent.$x(".//label[text()='First Dose']").parent().$x(".//input");


    private final ElementsCollection productIndicatorOptions = productIndicator.closest("lightning-base-combobox").$$x(".//lightning-base-combobox-item"),
            productTypeOptions = productType.closest("lightning-base-combobox").$$x(".//lightning-base-combobox-item");

    private final ICPOverlayTemplate productOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);

    @Override
    public IProductOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> productOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> productOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyCheckBoxFieldsDisabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(CHECKBOX.getName()))
                .forEach(r -> productOverlay.verifyCheckboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyCheckBoxFieldsEnabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(CHECKBOX.getName()))
                .forEach(r -> productOverlay.verifyCheckboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> productOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(ProductOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> productOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IProductOverlay selectProductIndicator(ProductIndicatorSnowflake value) {
        productIndicator.shouldBe(enabled).execute(jsClick());
        productIndicatorOptions.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .find(Condition.exactText(value.getLabelLocalized()))
                .execute(jsClick());
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay selectProductType(ProductTypeSnowflake value) {
        WaitUtils.until(() -> {
            productType.shouldBe(enabled).execute(jsClick());
            productTypeOptions.shouldHave(CollectionCondition.sizeGreaterThan(0))
                    .find(Condition.exactText(value.getLabelLocalized()))
                    .execute(jsClick());
        });
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay fillProductNameAsReported(String value) {
        productNameAsReported.clear();
        productNameAsReported.sendKeys(value);
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductIndicator(ProductIndicatorSnowflake expectedValue) {
        productIndicator.shouldHave(text(expectedValue.getLabelLocalized()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductIdentifier(String expectedValue) {
        productIdentifier.shouldHave(exactText(expectedValue));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductType(ProductTypeSnowflake expectedValue) {
        productType.shouldHave(text(expectedValue.getLabelLocalized()));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductNameAsReported(String expectedValue) {
        productNameAsReported.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductName(String expectedValue) {
        productName.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyGenericName(String expectedValue) {
        genericName.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyProductWarningDisplayed(String warningText, boolean isDisplayed) {
        verifyElementDisplayed($$("li").findBy(exactText(warningText)), isDisplayed);
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        waitForHTML();
        saveButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICPDBrowserOverlay openCPDBrowser() {
        cpdBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IProductOverlay verifyCPDBrowserCoded(boolean isCoded) {
        String expectedColor = isCoded ? "rgba(0, 153, 51, 1)" : "rgba(22, 50, 92, 1)";
        cpdBrowserIcon.shouldHave(cssValue("background-color", expectedColor), Duration.ofSeconds(15));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyWDBrowserCoded(boolean isCoded) {
        String expectedColor = isCoded ? "rgba(0, 153, 51, 1)" : "rgba(22, 50, 92, 1)";
        whoDrugBrowserIcon.shouldHave(cssValue("background-color", expectedColor), Duration.ofSeconds(15));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay openWhoDrugBrowser() {
        whoDrugBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IProductOverlay verifyPopupOpened() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text() = '%s']", field, errorMessage);
        if (isDisplayed) {
            $x(errorLocator).shouldBe(cssValue("color", "rgba(255, 181, 52, 1)"));
        } else {
            parent.$x(errorLocator).shouldBe(not(visible));
        }
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay fillResponsiblePhysician(String expectedValue) {
        responsiblePhysician.setValue(expectedValue);
        SeleniumUtils.selectFirstItemFromDropDown();
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay verifyFirstDose(String firstDoseValue) {
        firstDose.scrollIntoView(true).shouldHave(value(firstDoseValue));
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum ProductOverlayFields {
        PRODUCT_NAME_AS_REPORTED(INPUT.getName(), "Product Name As Reported"),
        PRODUCT_NAME(INPUT.getName(), "Product Name"),
        COUNTRY_DRUG_OBTAINED(INPUT.getName(), "Country where Drug was obtained"),
        DRUG_AUTHORIZATION_COUNTRY(INPUT.getName(), "Drug Authorization Country"),
        CONCENTRATION(INPUT.getName(), "Concentration"),
        UNIT(INPUT.getName(), "Unit"),
        FORMULATION(INPUT.getName(), "Formulation"),
        ACTION_TAKEN(INPUT.getName(), "Action Taken"),
        MANUFACTURER(INPUT.getName(), "Manufacturer"),
        LICENSE_NUMBER(INPUT.getName(), "License Number"),
        LICENSE_COUNTRY_REGION(INPUT.getName(), "License Country / Region"),
        MARKET_AUTHORIZATION_HOLDER(INPUT.getName(), "Market Authorization Holder"),
        LICENSE_TYPE(INPUT.getName(), "License Type"),
        FIRST_DOSE(INPUT.getName(), "First Dose"),
        CUMULATIVE_DOSE_TO_FIRST_EVENT(INPUT.getName(), "Cumulative Dose to first Event"),
        COMPANY_COMMENTS(INPUT.getName(), "Last Dose"),
        TIME_BETWEEN_FIRST_DOSE(INPUT.getName(), "Time between First Dose / Primary Event"),
        CUMULATIVE_DOSE_LAST_EVENT(INPUT.getName(), "Time between Last Dose / Primary Event"),
        CUMULATIVE_DOSAGE(INPUT.getName(), "Cumulative Dosage"),
        GESTATION_PERIOD_AT_EXPOSURE(INPUT.getName(), "Gestation Period At Exposure"),
        GENERIC_NAME(TEXTAREA.getName(), "Generic Name"),
        CASE_NARRATIVE(CHECKBOX.getName(), "Product Indicator"),
        PRODUCT_TYPE(CHECKBOX.getName(), "Product Type");

        public final String key;
        public final String name;

    }
}