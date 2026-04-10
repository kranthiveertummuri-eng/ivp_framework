package domain.web.featuresimpl;

import lombok.extern.java.Log;
import utils.StringUtilInternal;

import java.util.List;

@Log
public class FeatureExecutor {
    private final List<Feature> features;

    public FeatureExecutor(List<Feature> features) {
        this.features = features;
    }

    public void execute() {
        features.forEach(f -> {
            String name = StringUtilInternal.beatifyCamelCaseString(f.getClass().getSimpleName());
            performFeature(name, f);
//            AllureUtils.takeScreenshot(name);
        });
    }

    private void performFeature(String name, Feature feature) {
            log.info("INIT test-------> " + name + " in thread " + Thread.currentThread().getId());
            feature.init();
            log.info("Execute test-------> " + name + " in thread " + Thread.currentThread().getId());
            feature.execute();
    }
}