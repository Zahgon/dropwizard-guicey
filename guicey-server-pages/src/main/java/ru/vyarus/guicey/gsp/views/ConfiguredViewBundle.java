package ru.vyarus.guicey.gsp.views;

import io.dropwizard.core.Configuration;
import io.dropwizard.views.common.ViewBundle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.guicey.gsp.app.ServerPagesGlobalState;
import java.util.HashMap;
import java.util.Map;
import static ru.vyarus.dropwizard.guice.module.installer.util.Reporter.NEWLINE;
import static ru.vyarus.dropwizard.guice.module.installer.util.Reporter.TAB;

/**
 * Views bundle with custom configuration handling.
 *
 * @author Vyacheslav Rusakov
 * @since 11.01.2019
 */
public class ConfiguredViewBundle extends ViewBundle<Configuration> {

    private final Logger logger = LoggerFactory.getLogger(ConfiguredViewBundle.class);

    private final ServerPagesGlobalState globalConfig;

    /**
     * Create a view bundle.
     *
     * @param globalConfig configuration
     */
    public ConfiguredViewBundle(final ServerPagesGlobalState globalConfig) {
        super(globalConfig.getRenderers());
        this.globalConfig = globalConfig;
    }

    @Override
    public Map<String, Map<String, String>> getViewConfiguration(final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render views configuration.
     *
     * @param config views configuration
     * @return rendered configuration object for logs
     */
    private static String renderConfig(final Map<String, Map<String, String>> config) {
        final StringBuilder res = new StringBuilder(NEWLINE);
        if (config.isEmpty()) {
            res.append(TAB).append("empty configuration").append(NEWLINE);
        }
        for (Map.Entry<String, Map<String, String>> entry : config.entrySet()) {
            res.append(TAB).append(entry.getKey()).append(NEWLINE);
            if (entry.getValue().isEmpty()) {
                res.append(NEWLINE);
            }
            for (Map.Entry<String, String> ventry : entry.getValue().entrySet()) {
                res.append(TAB).append(TAB).append(ventry.getKey()).append(" = ").append(ventry.getValue()).append(NEWLINE);
            }
        }
        return res.toString();
    }
}
