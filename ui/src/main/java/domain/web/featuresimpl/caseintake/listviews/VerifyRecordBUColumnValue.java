package domain.web.featuresimpl.caseintake.listviews;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyRecordBUColumnValue implements Feature {

    private final String itemName;
    private final String expectedValue;

    public VerifyRecordBUColumnValue(String itemName, String expectedValue) {
        this.itemName = itemName;
        this.expectedValue = expectedValue;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedInboxItems()
                .verifyRecordBU(itemName, expectedValue);
        /*for (Map.Entry<String, String> entry : itemNamesAndStatus.entrySet()) {
            CaseIntakePageFactory.getWrappedInboxItems()
                    .verifyRecordBU(entry.getKey(), entry.getValue());
        }*/
    }
}
