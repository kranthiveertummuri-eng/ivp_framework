package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.models.sfobjects.RecordModel;
import domain.web.featuresimpl.Feature;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import data.dto.SecurityGroupDto;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

import static org.testng.Assert.assertEquals;

public class VerifySecurityGroupFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model, updatedModel;
    private List<SecurityGroupDto> securityModelList;
    private List<RecordModel> securityList;
    private boolean isAssigned;

    public VerifySecurityGroupFeature(InboxComponentModel model, boolean isAssigned, List<SecurityGroupDto> securityModelList) {
        this.securityModelList = securityModelList;
        this.model = model;
        this.isAssigned = isAssigned;
    }

    @Override
    public void init() {
        Selenide.sleep(3000);
        updatedModel = getIntakeByInbox(getIntakeByInbox(model));
        if (isAssigned) {
            securityList = SOQLHelpers.getSecurityUserOrGroupModelByIntakeId(updatedModel.getId());
        } else {
            securityList = SOQLHelpers.getSecurityGroupModelByIntakeId(updatedModel.getId());
        }
    }

    @Override
    public void execute() {
        assertEquals(securityModelList.size(), securityList.size(), "List of Security group is wrong!");
        IntStream.range(0, securityModelList.size()).forEach(index -> {
            if (Objects.nonNull(securityModelList.get(index).getName()))
                assertEquals(securityModelList.get(index).getName(), securityList.get(index).getName(), "Name of security group is wrong!");
            if (Objects.nonNull(securityModelList.get(index).getAccessLevel()))
                assertEquals(securityModelList.get(index).getAccessLevel(), securityList.get(index).getAccessLevel(), "Access level of security group is wrong!");
            if (Objects.nonNull(securityModelList.get(index).getRowCause()))
                assertEquals(securityModelList.get(index).getRowCause(), securityList.get(index).getRowCause(), "Row cause of security group is wrong!");
        });
    }
}