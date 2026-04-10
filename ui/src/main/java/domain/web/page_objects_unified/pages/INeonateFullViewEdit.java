package domain.web.page_objects_unified.pages;

public interface INeonateFullViewEdit {

    INeonateFullViewEdit setNeonateNumber(String neonateNumberValue);

    INeonateFullViewEdit setDeliveryDate(String deliveryDateValue);

    INeonateFullViewEdit selectBirthType(String birthTypeValue);

    INeonateFullViewEdit selectDeliveryType(String deliveryTypeValue);

    INeonateFullViewEdit selectFetalOutcome(String fetalOutcomeValue);

    INeonateFullViewEdit selectGender(String genderValue);

    INeonateFullViewEdit setWeight(String weight, String weightUnit);


    INeonateFullViewEdit setAPGARScore1(String apgarScore1Value);

    INeonateFullViewEdit setAPGARScore5(String apgarScore5Value);

    INeonateFullViewEdit setAPGARScore10(String apgarScore10Value);

    INeonateFullViewEdit setDeliveryNotes(String deliveryNotesValue);

}
