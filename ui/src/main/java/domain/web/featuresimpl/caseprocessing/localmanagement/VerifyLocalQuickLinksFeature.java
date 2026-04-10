package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;

public class VerifyLocalQuickLinksFeature implements Feature {

    private final Map<String, String> linksAndExpectedPageHeaders;

    public VerifyLocalQuickLinksFeature(Map<String, String> linksAndExpectedPageHeaders) {
        this.linksAndExpectedPageHeaders = linksAndExpectedPageHeaders;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        for (String linkText: linksAndExpectedPageHeaders.keySet()) {
            UnifiedPageFactory.getLocalPacketView()
                    .verifyGlobalLinkOpenPageWithHeader(linkText, linksAndExpectedPageHeaders.get(linkText));
        }
    }

}
