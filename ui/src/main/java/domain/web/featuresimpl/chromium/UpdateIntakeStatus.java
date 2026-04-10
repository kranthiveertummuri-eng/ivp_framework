package domain.web.featuresimpl.chromium;

import com.sforce.soap.partner.sobject.SObject;
import data.sobjectfields.IntakeFields;
import domain.web.featuresimpl.Feature;
import data.enums.AppUser;
import utils.wsc.WSC;

public class UpdateIntakeStatus implements Feature {

    private final String status;
    private final String intakeId;
    private AppUser appUser;

    public UpdateIntakeStatus(String intakeId, String status, AppUser appUser) {
        this.status = status;
        this.intakeId = intakeId;
        this.appUser = appUser;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        SObject cp = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        cp.setSObjectField(IntakeFields.ID.getName(), intakeId);
        cp.setSObjectField(IntakeFields.STATUS.getName(), status);
        WSC.update(cp, appUser);
    }
}
