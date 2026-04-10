package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.time.format.DateTimeFormatter;

public class VerifyMDNReceivedDateGmtFormatFeature implements Feature {

    private final DateTimeFormatter dateTimeFormatter;

    public VerifyMDNReceivedDateGmtFormatFeature(DateTimeFormatter dateTimeFormatter) {
        this.dateTimeFormatter = dateTimeFormatter;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getRecordPageHeader()
                .verifyMdnReceivedDateGMTLabelAndDateTimeFormat(dateTimeFormatter);
    }

}