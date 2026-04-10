package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;

public class VerifyLocalHeaderTitleFeature implements Feature {

    private final String pageHeader;

    public VerifyLocalHeaderTitleFeature(String pageHeader) {
        this.pageHeader = pageHeader;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
            UnifiedPageFactory.getLocalPacketView()
                    .verifyPageHeader(pageHeader);
    }

}
