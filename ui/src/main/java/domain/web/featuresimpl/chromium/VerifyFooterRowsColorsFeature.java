package domain.web.featuresimpl.chromium;

import data.enums.Color;
import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyFooterRowsColorsFeature implements Feature {

    private final Section section;
    private final Map<Integer, Color> footerRowsColors;

    public VerifyFooterRowsColorsFeature(Section section, Map<Integer, Color> footerRowsColors) {
        this.section = section;
        this.footerRowsColors = footerRowsColors;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                        .verifyFooterRowsColors(section, footerRowsColors);
    }
}
