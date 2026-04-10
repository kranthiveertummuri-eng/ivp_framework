package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyIntakeCreatedDateFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private List<SDDto> sdDtos;

    public VerifyIntakeCreatedDateFeature(InboxComponentModel model, SDDto... sdDtos) {
        this.model = model;
        this.sdDtos = Arrays.asList(sdDtos);
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        DateFormat userDateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm a");
        DateFormat dateFormatNeeded = new SimpleDateFormat("yyyy-MM-dd");
        waitForHTML();
        sdDtos.forEach(sdModel -> {
            SDTableFeature sdTableFeature = new SDTableFeature(sdModel);
            Date date = null;
            try {
                date = userDateFormat.parse(sdTableFeature.getCreatedDateValue());
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            String formattedDate = dateFormatNeeded.format(date);
            assertEquals(formattedDate, sdModel.getCreatedDate(), "Created date is wrong!");
        });
    }
}
