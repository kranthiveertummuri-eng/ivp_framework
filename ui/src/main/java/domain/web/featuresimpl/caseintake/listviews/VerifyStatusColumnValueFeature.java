package domain.web.featuresimpl.caseintake.listviews;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyStatusColumnValueFeature implements Feature {

    private final Map<String, String> itemNamesAndStatuses;

    public VerifyStatusColumnValueFeature(Map<String, String> itemNamesAndStatuses) {
        this.itemNamesAndStatuses = itemNamesAndStatuses;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        for (Map.Entry<String, String> entry : itemNamesAndStatuses.entrySet()) {
            CaseIntakePageFactory.getWrappedInboxItems()
                    .sortFirstColumnInDescOrder()
                    .verifyStatus(entry.getKey(), entry.getValue());
        }
    }
}
