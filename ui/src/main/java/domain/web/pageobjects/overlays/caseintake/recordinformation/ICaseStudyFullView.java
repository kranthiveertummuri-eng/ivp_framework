package domain.web.pageobjects.overlays.caseintake.recordinformation;

public interface ICaseStudyFullView {

    ICaseStudyFullView verifyHierarchyFields(boolean isCoded);

    ICaseStudyFullView verifyProtocolId(final String value);

    ICaseStudyFullView verifyStudyType(final String value);

    ICaseStudyFullView verifyStudyDescription(final String value);
}
