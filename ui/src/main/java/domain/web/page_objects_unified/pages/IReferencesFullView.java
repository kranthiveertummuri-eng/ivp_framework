package domain.web.page_objects_unified.pages;

public interface IReferencesFullView {

    IReferencesFullView verifyReferenceIdText(String referenceIdText);

    IReferencesFullView closeReferenceFullViewTab();

    IReferencesFullView verifyInternalText(String internalText);

    IReferencesFullView verifyTypeText(String typeText);

    IReferencesFullView verifyNoteText(String noteText);
}
