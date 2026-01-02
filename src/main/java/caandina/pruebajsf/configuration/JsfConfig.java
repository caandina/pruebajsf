package caandina.pruebajsf.configuration;

import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.faces.webapp.FacesServlet;

@Configuration
public class JsfConfig {

    @Bean
    public ServletRegistrationBean<FacesServlet> facesServletRegistration() {
        ServletRegistrationBean<FacesServlet> registration =
                new ServletRegistrationBean<>(new FacesServlet(), "*.xhtml");
        registration.setLoadOnStartup(1);
        return registration;
    }

    @Bean
    public ServletContextInitializer servletContextInitializer() {
        return servletContext -> {
            // Essential for Spring Boot + JSF to properly initialize resource handling
            servletContext.setInitParameter("com.sun.faces.forceLoadConfiguration", "true");

            // Default suffix for JSF views
            servletContext.setInitParameter("jakarta.faces.DEFAULT_SUFFIX", ".xhtml");

            // Optional: PrimeFaces settings
            servletContext.setInitParameter("primefaces.THEME", "saga"); // or "nova", "luna", etc.
            servletContext.setInitParameter("primefaces.FONT_AWESOME", "true"); // if using PF 13+

            // Optional: Other useful JSF params
            servletContext.setInitParameter("jakarta.faces.PROJECT_STAGE", "Development"); // or "Production"
        };
    }
}