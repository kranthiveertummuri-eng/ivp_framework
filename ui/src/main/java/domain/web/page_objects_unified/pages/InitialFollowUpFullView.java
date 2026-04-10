package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.CSRVersionFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.pages.APIPageFactory;
import org.testng.Assert;
import utils.TestContext;
import utils.TimeUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class InitialFollowUpFullView implements IInitialFollowUpFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private final SelenideElement pageParentElement = $x("//div[contains(@class,'windowViewMode-maximized')]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(pageParentElement);
    private final GridComponent gridComponent = new GridComponent(parent);

    @Override
    public IInitialFollowUpFullViewEdit clickEditButton() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }



    @Override
    public IInitialFollowUpFullView verifyLRD(String expectedLRD) {
        TimeUtils.tryWaitUntil(() -> expectedLRD.equals(fullViewComponent.getFieldTextByPartialFieldName(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(expectedLRD, fullViewComponent.getFieldTextByPartialFieldName(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel()));
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyMRD(String expectedMRD) {
        TimeUtils.tryWaitUntil(() -> expectedMRD.equals(fullViewComponent.getFieldText(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(expectedMRD, fullViewComponent.getFieldText(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel()));
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyCRD(String expectedCRD) {
        TimeUtils.tryWaitUntil(() -> expectedCRD.equals(fullViewComponent.getFieldText(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(expectedCRD, fullViewComponent.getFieldText(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel()));
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyInitialPartnerReceiptDateValue(String expectedDate) {
        TimeUtils.tryWaitUntil(() -> expectedDate.equals(fullViewComponent.getFieldText(CSRVersionFields.INITAL_PARTNER_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(expectedDate, fullViewComponent.getFieldText(CSRVersionFields.INITAL_PARTNER_RECEIPT_DATE.getLabel()));
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyLatestPartnerReceiptDateValue(String expectedDate) {
        TimeUtils.tryWaitUntil(() -> expectedDate.equals(fullViewComponent.getFieldTextByPartialFieldName(CSRVersionFields.LATEST_PARTNER_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(expectedDate, fullViewComponent.getFieldTextByPartialFieldName(CSRVersionFields.LATEST_PARTNER_RECEIPT_DATE.getLabel()));
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyInitialPartnerReceiptDate(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView verifyLatestPartnerReceiptDate(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }
    @Override
    public IInitialFollowUpFullView verifyLatestPartnerReceiptBackEndDate(String date) {
        String actual = APIPageFactory.getCSRVersionQuery().getLatestPartnerReceiptDateByIntakeId(TestContext.getIntakeNumber());
        Assert.assertEquals(date,actual.split("T")[0]);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }
    @Override
    public IInitialFollowUpFullView verifyInitialPartnerReceiptBackEndDate(String date) {
        String actual =APIPageFactory.getCSRVersionQuery().getInitialPartnerReceiptDateByIntakeId(TestContext.getIntakeNumber());
        Assert.assertEquals(date,actual.split("T")[0]);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IEventFullView verifyVersionTypeText(String VerTypText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Version Type", VerTypText);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyReasonAmendmentNullificationText(String reasomAmendmentText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reason for Amendment or Nullification", reasomAmendmentText);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyOtherReasonAmendmentNullificationText(String otherReasomAmendmentText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Other Reason for Amendment/Nullification", otherReasomAmendmentText);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyValuebyFieldName(String fieldName, String VerTypText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, fieldName, VerTypText);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyValueFormatbyFieldName(String fieldName, String format) {
        String value = fullViewComponent.getFieldTextByPartialFieldName(fieldName);
        try {
            new SimpleDateFormat(format, Locale.ENGLISH)
                    .parse(value);
        } catch (ParseException e) {
            Assert.fail(fieldName + " value can not be parsed; obtained format is wrong");
        }
        return UnifiedPageFactory.getEventFullView();
    }
}
