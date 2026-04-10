package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LiteratureComponentModel {
    private String author;
    private String title;
    private String journal;
    private String year;
    private String volume;
    private String pages;
    private String digitalObjectIdentifier;
    String countryOfPublication;
    String testResearchClassification;

}
