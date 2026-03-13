package nationalfund.gov.in.configuration;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

	@Bean
    public FilterRegistrationBean<HttpMethodFilter> loggingFilter() {
        FilterRegistrationBean<HttpMethodFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new HttpMethodFilter());
        registrationBean.addUrlPatterns("/*");
        return registrationBean;
    }
}
