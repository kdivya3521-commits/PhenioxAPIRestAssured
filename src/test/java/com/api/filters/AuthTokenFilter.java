package com.api.filters;

import com.api.constants.Role;
import com.api.utils.AuthTokenProvider;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class AuthTokenFilter implements Filter{
	private final Role role;

    public AuthTokenFilter(Role role) {
        this.role = role;
    }

    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
            FilterContext ctx) {

        requestSpec.replaceHeader("Authorization", AuthTokenProvider.getToken(role));
        Response response = ctx.next(requestSpec, responseSpec);

        if (response.getStatusCode() == 401) {
            String freshToken = AuthTokenProvider.refreshToken(role);
            requestSpec.replaceHeader("Authorization", "Bearer " + freshToken);
            response = ctx.next(requestSpec, responseSpec);
        }

        return response;
    }
}
