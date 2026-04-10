package domain.web.featuresimpl.caseintake.listviews;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyInvalidJustificationColumnValue implements Feature {

    private final Map<String, String> itemNamesAndInvalidJustifications;

    public VerifyInvalidJustificationColumnValue(Map<String, String> itemNamesAndInvalidJustifications) {
        this.itemNamesAndInvalidJustifications = itemNamesAndInvalidJustifications;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        for (Map.Entry<String, String> entry : itemNamesAndInvalidJustifications.entrySet()) {
            CaseIntakePageFactory.getWrappedInboxItems()
                    .sortFirstColumnInDescOrder()
                    .verifyJustification(entry.getKey(), entry.getValue());
        }
    }
}
