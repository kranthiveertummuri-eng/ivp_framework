package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;

import java.util.List;
import java.util.stream.IntStream;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class VerifyInitialFollowUpFieldsUsingDataBaseFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private List<String> canonicalListValue;

    public VerifyInitialFollowUpFieldsUsingDataBaseFeature(InboxComponentModel model, List<String> canonicalListValue) {
        this.model = model;
        this.canonicalListValue = canonicalListValue;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String LRD = SOQLHelpers.getLRDFromIntakeByInboxId(model.getId());
        String MRD = SOQLHelpers.getMRDFromIntakeByInboxId(model.getId());
        assertEquals(LRD, MRD, "Local receipt date and Manufacturer receipt date are wrong!");
        List<String> canonicalIdList = SOQLHelpers.getCanonicalIdValueByInboxId(model.getId());
        IntStream.range(0, canonicalIdList.size()).forEach(d -> {
            if (canonicalListValue.get(d).equals("")) {
                assertTrue(canonicalIdList.get(d) == null, "Canonical Id is not blank!");
            } else {
                assertEquals(canonicalIdList.get(d), canonicalListValue.get(d), "Canonical Id is wrong!");
            }
        });
    }
}