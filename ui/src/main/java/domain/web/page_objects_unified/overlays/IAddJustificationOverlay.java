package domain.web.page_objects_unified.overlays;


import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;

public interface IAddJustificationOverlay {

    IAddJustificationOverlay selectJustification(String justification);

    IAddJustificationOverlay markSuspectedFollowUpAndProvideJustification();

    IAddJustificationOverlay selectRelationshipStatusAndProvideJustification(RelationshipStatus relationshipStatus, Justification justification);

    IAddJustificationOverlay selectRelationshipStatusAndProvideJustificationWithoutSectionsExpanding(RelationshipStatus relationshipStatus, Justification justification);

    IDuplicateSearchPage clickOkButton();
}
