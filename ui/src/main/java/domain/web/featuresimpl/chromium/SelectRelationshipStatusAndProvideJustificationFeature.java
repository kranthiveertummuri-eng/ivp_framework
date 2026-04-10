package domain.web.featuresimpl.chromium;

import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class SelectRelationshipStatusAndProvideJustificationFeature implements Feature {

    private final RelationshipStatus relationshipStatus;
    private final Justification justification;


    public SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus relationshipStatus, Justification justification) {
        this.relationshipStatus = relationshipStatus;
        this.justification = justification;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getAddJustificationOverley()
                .selectRelationshipStatusAndProvideJustification(relationshipStatus, justification);

    }
}
