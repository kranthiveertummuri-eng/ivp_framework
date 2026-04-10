package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ISubstanceInformationFullViewPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;
import java.util.Set;

public class VerifySubstanceSectionTooltipsFeature extends IntakeRecordBaseFeature implements Feature {

    private final String substanceName;
    private final Map<String, String> substanceTooltipMap;

    public VerifySubstanceSectionTooltipsFeature(String substanceName, Map<String, String> substanceTooltipMap) {
        this.substanceName = substanceName;
        this.substanceTooltipMap = substanceTooltipMap;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ISubstanceInformationFullViewPage iSubstanceInformationFullViewPage = UnifiedPageFactory.getProductFullView().clickOnSubstanceInGrid(substanceName);
        Set<Map.Entry<String, String>> entries = substanceTooltipMap.entrySet();
        entries.forEach(el -> iSubstanceInformationFullViewPage.verifyToolTip(el.getKey(), el.getValue()));
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}