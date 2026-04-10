package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.models.caseprocessing.LocalProductModel;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.APPROVAL_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.PRODUCT_CATEGORY__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.PRODUCT_INDICATOR__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LocalPacketProdView implements ILocalPacketProdView {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private final GridComponent gridComponent = new GridComponent(parent);

    @Override
    public ILocalPacketProdVaccineView clickOnVaccineInGrid(String vaccineProductName) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.VACCINE.getText(), vaccineProductName);
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }
    @Override
    public ILocalPacketProdVaccineFullViewEdit clickOnVaccineEditInGrid(String vaccineProductName) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.VACCINE.getText(), vaccineProductName);
        return UnifiedPageFactory.getLocalPacketProdVaccineFullViewEdit();
    }
    @Override
    public ILocalPacketProdDeviceView clickOnDeviceInGrid(String deviceProductName) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.DEVICE.getText(), deviceProductName);
        return UnifiedPageFactory.getLocalPacketProdDeviceView();
    }
    @Override
    public ILocalPacketProdDeviceFullViewEdit clickOnDeviceEditInGrid(String deviceProductName) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.DEVICE.getText(), deviceProductName);
        return UnifiedPageFactory.getLocalPacketProdVDeviceFullViewEdit();
    }
    @Override
    public ILocalPacketProdView verifyProductName(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()), value, "Product Name does not match");
        return UnifiedPageFactory.getLocalPacketProdView();
    }
    @Override
    public ILocalPacketProdView verifyApprovalNameFormula(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(APPROVAL_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(APPROVAL_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()), value, "Approval Name does not match");
        return UnifiedPageFactory.getLocalPacketProdView();
    }
    @Override
    public ILocalPacketProdView verifyProductIndicator(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(PRODUCT_INDICATOR__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(PRODUCT_INDICATOR__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()), value, "Product Indicator does not match");
        return UnifiedPageFactory.getLocalPacketProdView();
    }

    @Override
    public ILocalPacketProdView verifyProductCategory(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(PRODUCT_CATEGORY__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(PRODUCT_CATEGORY__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel()), value, "Product Category does not match");
        return UnifiedPageFactory.getLocalPacketProdView();
    }

    @Override
    public ILocalPacketProdView verifyAllFields(LocalProductModel localProductModel) {
        if (Objects.nonNull(localProductModel.getProductName())) {
            verifyProductName(localProductModel.getProductName());
        }
        if (Objects.nonNull(localProductModel.getApprovalNameFormula())) {
            verifyApprovalNameFormula(localProductModel.getApprovalNameFormula());
        }
        if (Objects.nonNull(localProductModel.getProductIndicator())) {
            verifyProductIndicator(localProductModel.getProductIndicator());
        }
        if (Objects.nonNull(localProductModel.getProductCategory())) {
            verifyProductCategory(localProductModel.getProductCategory());
        }
        return UnifiedPageFactory.getLocalPacketProdView();
    }


}
