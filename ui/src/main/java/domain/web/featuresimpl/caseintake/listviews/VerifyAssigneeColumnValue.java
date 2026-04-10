package domain.web.featuresimpl.caseintake.listviews;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyAssigneeColumnValue implements Feature {

    private final Map<String, String> itemNamesAndStatus;

    public VerifyAssigneeColumnValue(Map<String, String> itemNamesAndStatus) {
        this.itemNamesAndStatus = itemNamesAndStatus;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        for (Map.Entry<String, String> entry : itemNamesAndStatus.entrySet()) {
            CaseIntakePageFactory.getWrappedInboxItems()
                    .sortFirstColumnInDescOrder()
                    .verifyAssignee(entry.getKey(), entry.getValue());
        }
    }
}
