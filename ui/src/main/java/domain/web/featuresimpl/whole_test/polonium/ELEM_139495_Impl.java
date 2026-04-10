package domain.web.featuresimpl.whole_test.polonium;

import data.enums.AppUser;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class ELEM_139495_Impl implements Feature {

    private final DateTimeFormatter expectedFormat = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-yyyy hh:mm a").toFormatter();;
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getRecordPageHeader()
                .verifyDateReceivedGMTLabelAndDateTimeFormat(expectedFormat);
    }
}
