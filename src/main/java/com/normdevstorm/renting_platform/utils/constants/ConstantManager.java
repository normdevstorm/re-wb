package com.normdevstorm.renting_platform.utils.constants;

import java.util.ArrayList;
import java.util.List;

public class ConstantManager {
    public static final String[]  URL_WHITE_LIST = {"/auth/**", "/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/v1/api-docs/**"};
    public static final String  LOGIN_ENDPOINT = "/auth/login";
    public static final ArrayList<String> SHOULD_NOT_FILTER_JWT_PATHS = new ArrayList<>(List.of(
            "/auth/signup",
            "/auth/refresh-token",
            "/swagger-ui/**",
            "/v1/api-docs"
    ));
}
