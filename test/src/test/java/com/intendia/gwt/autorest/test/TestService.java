package com.intendia.gwt.autorest.test;

import com.intendia.gwt.autorest.client.AutoRestGwt;
import java.util.List;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;

@AutoRestGwt @Path("api") @Produces("*/*") @Consumes("*/*")
public interface TestService {
    @Produces("application/json") @Consumes("application/json")
    @GET @Path("foo") List<String> foo(@QueryParam("bar") String bar);
}