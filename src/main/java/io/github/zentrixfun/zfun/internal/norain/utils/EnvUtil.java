package io.github.zentrixfun.zfun.internal.norain.utils;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EnvUtil {
    public static Properties gitInfo = null;

    public void init() {
        try (var resource = ZentrixFun.class.getResourceAsStream("/git.properties")) {
            var prop = new Properties();
            prop.load(resource);

            gitInfo = prop;
        } catch (IOException e) {
            ZentrixFun.logger().log(Level.WARNING, "Failed to load build information", e);
        }
    }

    private String getProperty(String key) {
        return gitInfo == null ? "null" : gitInfo.getProperty(key);
    }

    public String getBuildTime() {
        return getProperty("git.build.time");
    }

    public String getBuildCommitID() {
        return getProperty("git.commit.id.abbrev");
    }

    public String getBranch() {
        return getProperty("git.branch");
    }
}
