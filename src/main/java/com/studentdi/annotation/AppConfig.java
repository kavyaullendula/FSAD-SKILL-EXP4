package com.studentdi.annotation;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.studentdi.annotation")
public class AppConfig {
    // Spring will auto-detect @Component classes in the package.
    // Additional explicit @Bean definitions can be added here if needed.
}
