package com.mazenscode.checkout.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PayTabsConfig {

    @Value("${paytabs.profile-id}")
    private String profileId;

    @Value("${paytabs.server-key}")
    private String serverKey;

    @Value("${paytabs.base-url}")
    private String baseUrl;

    @Value("${paytabs.return-url}")
    private String returnUrl;

    public String getProfileId() {
        return profileId;
    }

    public String getServerKey() {
        return serverKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getReturnUrl() {
        return returnUrl;
    }
}
