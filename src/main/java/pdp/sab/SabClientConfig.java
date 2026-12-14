package pdp.sab;

import pdp.UserAgent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static pdp.teams.VootClientConfig.URN_COLLAB_PERSON_EXAMPLE_COM_ADMIN;

@Configuration
public class SabClientConfig {

    @Bean
    @Profile({"devconf", "test", "acc", "prod"})
    public SabClient sabClient(@Value("${sab.userName}") String userName,
                               @Value("${sab.password}") String password,
                               @Value("${sab.endpoint}") String endpoint,
                               @Value("${info.build.version}") String version,
                               @Value("${USER_AGENT_EXTRA:}") String userAgentExtra) {
        return new SabClient(userName, password, endpoint, UserAgent.of(version, userAgentExtra));
    }

    @Bean
    @Profile({"dev", "perf", "no-csrf", "mail", "local"})
    public SabClient mockSabClient(@Value("${sab.userName}") String userName,
                                   @Value("${sab.password}") String password,
                                   @Value("${sab.endpoint}") String endpoint,
                               @Value("${info.build.version}") String version,
                               @Value("${USER_AGENT_EXTRA:}") String userAgentExtra) {
        return new SabClient(userName, password, endpoint, UserAgent.of(version, userAgentExtra)) {
            @Override
            public List<String> roles(String userUrn) {
        /*
         * These are the groups names defined in the test set of policies
         */
                return URN_COLLAB_PERSON_EXAMPLE_COM_ADMIN.equals(userUrn) ?
                    Arrays.asList(
                        "OperationeelBeheerder",
                        "Instellingsbevoegde"
                    ) : Collections.emptyList();
            }
        };
    }

}
