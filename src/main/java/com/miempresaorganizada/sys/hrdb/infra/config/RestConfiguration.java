package es.soaint.sys.notification.config;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RestConfiguration extends RouteBuilder {

    @Value("${camel.apidoc.contextPath}")
    private String apiContextPath;

    @Value("${camel.apidoc.enableCors}")
    private Boolean enableCors;

    @Value("${camel.apidoc.title}")
    private String apiTitle;

    @Value("${camel.apidoc.version}")
    private String apiVersion;

    @Value("${camel.rest.context-path}")
    private String restContextPath;

    public void configure() throws Exception {

        restConfiguration()
                .component("servlet")
                .dataFormatProperty("prettyPrint", "true")
                .contextPath(restContextPath)
                .apiContextPath(apiContextPath)
                .apiProperty("api.title", apiTitle)
                .apiProperty("api.version", apiVersion)
                .apiProperty("cors", enableCors.toString())
                .enableCORS(true)
                .corsHeaderProperty("Access-Control-Allow-Headers", "Authorization, Origin, Accept, Content-Type, Access-Control-Request-Method, Access-Control-Request-Headers");

    }
}
