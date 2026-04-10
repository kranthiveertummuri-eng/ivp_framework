package domain.web.pageobjects.overlays.caseintake.recordinformation.parent;

public interface IParentFullView {

    IParentFullView verifyInitial(String initial);

    IParentFullView verifyDateOfBirth(String dateOfBirth);

    IParentFullView verifyAge(Integer age, String ageUnit);

    IParentFullView verifyGender(String gender);

    IParentFullView verifyWeight(Double weight);

    IParentFullView verifyHeight(Double height);

    IParentFullView verifyComments(String studyComments);
}
