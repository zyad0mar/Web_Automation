package tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ProductApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://fakestoreapi.com";
    }

    // GET tests
    @Test
    public void getAllProducts() {
        Response res = given()
                .when()
                .get("/products");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertTrue(res.jsonPath().getList("$").size() > 0);
    }

    @Test
    public void getSingleProduct() {
        Response res = given()
                .when()
                .get("/products/1");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("id"), 1);
    }

    // POST test
    @Test
    public void addNewProduct() {
        String body = "{\n" +
                "  \"title\": \"Test Backpack\",\n" +
                "  \"price\": 29.99,\n" +
                "  \"category\": \"bags\"\n" +
                "}";

        Response res = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/products");

        Assert.assertEquals(res.getStatusCode(), 201);
        Assert.assertEquals(res.jsonPath().getString("title"), "Test Backpack");
    }

    // Negative test
    @Test
    public void getInvalidEndpoint() {
        Response res = given()
                .when()
                .get("/wrong_url");

        Assert.assertEquals(res.getStatusCode(), 404);
    }
}
