package customconfig.tenantoption.PRODUCT_ENCODING.FORMULATION_MATCHING_OPTION._3.beryllium.ci.cpd.v_8_1;

import com.atlassian.jira.rest.client.api.domain.Priority;
import org.testng.annotations.Test;

public class Example {

    @Test(priority=-1)
    public void a() {
        System.out.println("This should NOT print (methodA is ignored)");
    }

    @Test(enabled = false)
    public void b() {
        System.out.println("methodB is running");
    }

    @Test(dependsOnMethods = {"b"}, priority = 1)
    public void c() {
        System.out.println("methodC is running");
    }
}
