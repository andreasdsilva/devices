package global.challenge.devices.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import global.challenge.devices.config.StringToDeviceStateConverter;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final StringToDeviceStateConverter stringToDeviceStateConverter;

    public WebConfig(StringToDeviceStateConverter stringToDeviceStateConverter) {
        this.stringToDeviceStateConverter = stringToDeviceStateConverter;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(stringToDeviceStateConverter);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
