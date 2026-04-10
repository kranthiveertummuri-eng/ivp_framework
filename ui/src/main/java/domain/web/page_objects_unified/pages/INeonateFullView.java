package domain.web.page_objects_unified.pages;

public interface INeonateFullView {

    INeonateFullView verifyNeonateNumber(String neonateNumberValue);

    INeonateFullView verifyDeliveryDate(String deliveryDateValue);

    INeonateFullView verifyBirthType(String birthTypeValue);

    INeonateFullView verifyDeliveryType(String deliveryTypeValue);

    INeonateFullView verifyFetalOutcome(String fetalOutcomeValue);

    INeonateFullView verifyGender(String genderValue);

    INeonateFullView verifyWeight(String weight, String weightUnit);


    INeonateFullView verifyAPGARScore1(String apgarScore1Value);

    INeonateFullView verifyAPGARScore5(String apgarScore5Value);

    INeonateFullView verifyAPGARScore10(String apgarScore10Value);

    INeonateFullView verifyDeliveryNotes(String deliveryNotesValue);

}
