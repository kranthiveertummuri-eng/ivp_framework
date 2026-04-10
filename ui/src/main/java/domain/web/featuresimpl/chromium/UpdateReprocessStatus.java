package domain.web.featuresimpl.chromium;

import com.sforce.soap.partner.sobject.SObject;
import data.sobjectfields.IntakeFields;
import domain.web.featuresimpl.Feature;
import data.enums.AppUser;
import utils.wsc.WSC;

public class UpdateReprocessStatus implements Feature {

    private final String status;
    private final String intakeId;
    private final String errorType;
    private AppUser appUser;

    public UpdateReprocessStatus(String intakeId, String status, AppUser appUser, String errorType) {
        this.status = status;
        this.intakeId = intakeId;
        this.appUser = appUser;
        this.errorType = errorType;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        SObject cp = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        cp.setSObjectField(IntakeFields.ID.getName(), intakeId);
        cp.setSObjectField(IntakeFields.PROCESSING_ERROR_TYPE.getName(), status);
        cp.setSObjectField(IntakeFields.PROCESSING_ERROR.getName(),errorType);
        WSC.update(cp, appUser);
    }
}
