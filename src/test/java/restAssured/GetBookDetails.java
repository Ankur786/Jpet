package restAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.config.SSLConfig;
import io.restassured.response.ResponseBody;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class GetBookDetails {
    @Test (enabled=false)
    public void iterateHeaders()
    {
        RestAssured.baseURI="https://demoqa.com/BookStore/v1/Books";
        RequestSpecification httpRequest = RestAssured.given()
                .config(RestAssured.config()
                        .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()));
        Response response = httpRequest.get("");
        Headers allHeaders = response.headers();
        //All the header information
        for(Header header: allHeaders)
        {
            System.out.println("Key: "+header.getName()+" Value: "+header.getValue());
        }
    }

    @Test (enabled=false)
    public void getBooksDetails()
    {
            RestAssured.baseURI = "https://demoqa.com";
            RequestSpecification httpRequest = RestAssured.given()
                    .config(RestAssured.config()
                            .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()));
            Response response = httpRequest.request(Method.GET, "/BookStore/v1/Books");
            int code = response.getStatusCode();
            System.out.println("Response code: " + code);
            System.out.println("Response Status: " + response.getStatusLine());

            Assert.assertEquals(200, code);
            System.out.println("Status code is matching");
        }

    @Test (enabled = false)
    public void queryParam()
    {
        RestAssured.baseURI = "https://bookstore.toolsqa.com/BookStore/v1";
        RequestSpecification httpRequest = RestAssured.given()
                .config(RestAssured.config()
                        .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()));
        Response res = httpRequest
                .queryParam("ISBN", "9781449325862")
                .get("/Book");
        String responseBody = res.getBody().asString();
        JsonPath jpath = new JsonPath(responseBody);
        String title = jpath.getString("title");
        System.out.println("Book title is: " + title);

        String author = jpath.getString("author");
        System.out.println("Author is: " + author);
    }


    // Getting single data at a time by using this...
    @Test
    public void JsonPlaceHolderData()
    {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/posts/";
        RequestSpecification httpRequest = RestAssured.given()
                .config(RestAssured.config()
                        .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()));
        Response res = httpRequest
                .get("/4");
        String responseBody = res.getBody().asString();
        JsonPath jpath = new JsonPath(responseBody);

        int statusCode = res.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        //For Validation
        Assert.assertEquals(200, statusCode);

        // Getting userID
        String userID = jpath.getString("userId");
        System.out.println("UserId  is: " + userID);

        // Getting Id
        String id = jpath.getString("id");
        System.out.println("ID is: " + id);

        // Getting Title
        String title = jpath.getString("title");
        System.out.println("The Title is: " + title);

        // Getting body data
        String body = jpath.getString("body");
        System.out.println("The Body is: " + body);
    }

}

