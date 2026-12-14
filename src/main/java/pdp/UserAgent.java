package pdp;

import org.springframework.util.StringUtils;

public final class UserAgent {

    public static final String APPLICATION_NAME = "pdp";

    private UserAgent() {
    }

    /**
     * Builds <code>pdp/{version}[/{extra}]</code>, e.g. <code>pdp/1.2.3/prod/docker1rood</code>.
     */
    public static String of(String version, String extra) {
        return APPLICATION_NAME + "/" + version + (StringUtils.hasText(extra) ? "/" + extra : "");
    }
}
