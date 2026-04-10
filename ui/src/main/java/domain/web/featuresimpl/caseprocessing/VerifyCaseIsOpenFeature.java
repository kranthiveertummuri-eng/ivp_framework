package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;

@Log
public class VerifyCaseIsOpenFeature implements Feature {
    private final String caseNumber;

    public VerifyCaseIsOpenFeature(String caseNumber) {
        this.caseNumber = caseNumber;

    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCPRecordPageHeader()
                .verifyCaseNumber(caseNumber);
    }
}
