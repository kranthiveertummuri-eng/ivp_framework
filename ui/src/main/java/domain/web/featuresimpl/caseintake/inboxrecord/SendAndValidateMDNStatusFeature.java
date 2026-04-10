package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import compute.ComputeAPI;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import static com.codeborne.selenide.Selenide.sleep;
import static utils.JavaScriptFunction.waitForHTML;

public class SendAndValidateMDNStatusFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    MDNStatusSnowflake mdnStatus;

    public SendAndValidateMDNStatusFeature(InboxComponentModel model, MDNStatusSnowflake mdnStatus) {
        this.model = model;
        this.mdnStatus = mdnStatus;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, InboxComponentModel.builder()
                .inboxItem(model.getInboxItem())
                .id(model.getId())
                .build());
        waitForHTML(Duration.ofSeconds(120));
    }

    @Override
    public void execute() {
        new ComputeAPI().updateMDNStatus(model.getInboxItem(), mdnStatus);
        int count = 0;
        while (!page.recordPageHeader().verifyMDNStatusDisplayed(mdnStatus.getLabelLocalized()) & count < 30) {
            sleep(5000);
            Selenide.refresh();
            count++;
        }
        page.recordPageHeader().verifyMDNStatus(mdnStatus.getLabelLocalized());

        if (mdnStatus.equals(MDNStatusSnowflake.MDN_RECEIVED)) {
            DateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
            String currentDate = formatter.format(new Date()).toUpperCase();
            page.recordPageHeader().verifyMDNDate(currentDate);
        }
    }
}