package domain.web.pageobjects.components.caseintake;

public interface ILightningInput {
    void verifyIsFieldEditable(Boolean state);

    void verifyIsFieldVisible(Boolean state);
    void setValue(String value);
}
