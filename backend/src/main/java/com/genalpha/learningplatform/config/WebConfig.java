// package com.genalpha.learningplatform.config;

// import java.util.Objects;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.lang.NonNull;
// import org.springframework.lang.Nullable;
// import org.springframework.web.servlet.config.annotation.CorsRegistry;
// import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @Configuration
// public class WebConfig implements WebMvcConfigurer {

//     private static final String API_PATH = "/api/**";

//     @Value("${app.cors.allowed-origins:http://localhost:3000}")
//     private String[] allowedOrigins = new String[0];

//     @Value("${app.cors.allowed-methods:GET,POST,PUT,DELETE,OPTIONS,PATCH}")
//     private String[] allowedMethods = new String[0];

//     @Value("${app.cors.allowed-headers:*}")
//     private String[] allowedHeaders = new String[0];

//     @Value("${app.cors.allow-credentials:true}")
//     private boolean allowCredentials;

//     @Value("${app.cors.max-age:3600}")
//     private long maxAge;

//     @Override
//     public void addCorsMappings(@NonNull CorsRegistry registry) {
//         registry.addMapping(API_PATH)
//                 .allowedOriginPatterns(normalize(allowedOrigins))
//                 .allowedMethods(normalize(allowedMethods))
//                 .allowedHeaders(normalize(allowedHeaders))
//                 .allowCredentials(allowCredentials)
//                 .maxAge(maxAge);
//     }

//     /**
//      * Trim and drop empty values to avoid accidental open CORS configs.
//      */
//     @NonNull
//     private String[] normalize(@Nullable String[] values) {
//         if (values == null) {
//             return new String[0];
//         }
//         Objects.requireNonNull(values);
//         int count = 0;
//         for (String value : values) {
//             if (value != null && !value.trim().isEmpty()) {
//                 count++;
//             }
//         }
//         String[] cleaned = new String[count];
//         int idx = 0;
//         for (String value : values) {
//             if (value != null) {
//                 String trimmed = value.trim();
//                 if (!trimmed.isEmpty()) {
//                     cleaned[idx++] = trimmed;
//                 }
//             }
//         }
//         return cleaned;
//     }
// }
package com.genalpha.learningplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;
import java.util.Collections;

@Configuration
public class WebConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        
        // Allow your frontend origin
        config.setAllowedOrigins(Arrays.asList(
            "http://localhost:5173",
            "http://localhost:3000",
            "http://localhost:5174"
        ));
        
        // Allow all HTTP methods
        config.setAllowedMethods(Arrays.asList(
            "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
        ));
        
        // Allow all headers
        config.setAllowedHeaders(Collections.singletonList("*"));
        
        // Allow credentials (cookies, authorization headers)
        config.setAllowCredentials(true);
        
        // How long the response from a pre-flight request can be cached
        config.setMaxAge(3600L);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", config);
        
        return new CorsFilter(source);
    }
}