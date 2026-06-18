package restAssured;

import io.restassured.config.SSLConfig;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class GetReqRes {
    @Test
    public void getUser()
    {
        RestAssured.baseURI="https://reqres.in/";
        given().config(RestAssured.config()
                        .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()))
                .header("x-api-key","reqres_3d74667b02be46d3becef9d68e5e7665")
                .when().get("api/users?page=2")
                .then().statusCode(200);
    }
}