package nationalfund.gov.in.configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.security.web.session.SessionInformationExpiredEvent;
import org.springframework.security.web.session.SessionInformationExpiredStrategy;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


import jakarta.servlet.http.HttpServletResponse;


@Configuration
@EnableWebSecurity
public class SpringSecurity   {

	@Autowired
    private UserDetailsService userDetailsService;

	@Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }
	@Bean
    public static PasswordEncoder passwordEncoder(){
        return new CustomNoOpPasswordEncoder();
    }

    @SuppressWarnings("removal")
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests((authorize) ->
                        authorize.requestMatchers("/registration/**").permitAll()
                                .requestMatchers("/index").permitAll()
                                .requestMatchers(HttpMethod.GET, "/**").permitAll() 
                                .requestMatchers(HttpMethod.POST, "/**").permitAll() 
                                .requestMatchers(HttpMethod.PUT, "/**").denyAll()    
                                .requestMatchers(HttpMethod.DELETE, "/**").denyAll() 
                                .requestMatchers(HttpMethod.TRACE, "/**").denyAll()  
                                .requestMatchers(HttpMethod.OPTIONS, "/**").denyAll()
                                .requestMatchers("/instrcution").permitAll()
                                .requestMatchers("/aboutus").permitAll()
                                .requestMatchers("/registrationind").permitAll()
                                .requestMatchers("/login").permitAll()
                                .requestMatchers("/resources/**").permitAll()
                                .requestMatchers("/national/**").permitAll()
                                .requestMatchers("/", "/forget-password").permitAll()
                                .requestMatchers("/css/**").permitAll()
                                .requestMatchers("/js/**").permitAll()
                                .requestMatchers("/pdf/**").permitAll()
                                .requestMatchers("/customejs/**").permitAll()
                                .requestMatchers("/generateOTp2/**").permitAll() 
                                .requestMatchers("/icons/**").permitAll()
                                .requestMatchers("/static/**").permitAll()
                                .requestMatchers("/*plugins/**").permitAll()
                                .requestMatchers("http://10.247.207.72:8080/**").permitAll()
                                .requestMatchers("/error/**").permitAll()
                                .requestMatchers("/images/**").permitAll()
                                .requestMatchers("/braille/**").permitAll()
                                .requestMatchers("/*.js").permitAll()
                                .requestMatchers("braille/user/**").hasRole("USER")
                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                .requestMatchers("/orguser").hasRole("ORGUSER")
                                .requestMatchers("/individualuser/**").hasRole("INDIVIDUALUSER")
                ).formLogin(
                form -> form
                        .loginPage("/")
                        .loginProcessingUrl("/login")
                        .successHandler(new Securityhandler())
                        .failureUrl("/login?error=true")
                        .permitAll()
                   )
                
                .logout(
                logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .logoutSuccessUrl("/?logout=true")
                        .deleteCookies("JSESSIONID")
                        .permitAll()
        )
                .sessionManagement(session ->
                session
                    .maximumSessions(1) // Limit to one session per user
                    .sessionRegistry(sessionRegistry())
                    .expiredSessionStrategy(sessionInformationExpiredStrategy())
            )
       ;
        return http.build();
    }

    

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth
                .userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
    }
    
    @Bean
    public SavedRequestAwareAuthenticationSuccessHandler savedRequestAwareAuthenticationSuccessHandler() {
        SavedRequestAwareAuthenticationSuccessHandler handler =
                new SavedRequestAwareAuthenticationSuccessHandler();
        handler.setTargetUrlParameter("**/continue"); // Set the target URL parameter to match your URL fragment
        handler.setDefaultTargetUrl("/braille/user/dashboard"); // Set the default target URL after successful login
        return handler;
    }
    @Bean
    public SessionInformationExpiredStrategy sessionInformationExpiredStrategy() {
        return new SessionInformationExpiredStrategy() {
            @Override
            public void onExpiredSessionDetected(SessionInformationExpiredEvent event) throws java.io.IOException {
                HttpServletResponse response = (HttpServletResponse) event.getResponse();
                response.sendRedirect("/login?expired");
            }
        };
    }
  
}
