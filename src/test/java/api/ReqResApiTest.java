package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

/**
 * API tests against https://reqres.in (public mock REST API - good for demoing
 * GET/POST/PUT/DELETE coverage without needing your own backend).
 *
 * Swap the baseUri for your own project's API when you have one to test against.
 */
public class ReqResApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test(description = "GET single user should return 200 and correct user id")
    public void getSingleUserReturnsCorrectId() {
        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        int id = response.jsonPath().getInt("data.id");
        Assert.assertEquals(id, 2, "Expected returned user id to match requested id");
    }

    @Test(description = "GET non-existent user should return 404")
    public void getMissingUserReturns404() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users/23")
                .then()
                .statusCode(404);
    }

    @Test(description = "POST create user should return 201 with the submitted data echoed back")
    public void createUserReturns201() {
        String requestBody = "{ \"name\": \"morpheus\", \"job\": \"leader\" }";

        given()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", org.hamcrest.Matchers.equalTo("morpheus"))
                .body("job", org.hamcrest.Matchers.equalTo("leader"))
                .body("id", org.hamcrest.Matchers.notNullValue());
    }

    @Test(description = "PUT update user should return 200 with updated job field")
    public void updateUserReturns200() {
        String requestBody = "{ \"name\": \"morpheus\", \"job\": \"zion resident\" }";

        given()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .put("/users/2")
                .then()
                .statusCode(200)
                .body("job", org.hamcrest.Matchers.equalTo("zion resident"));
    }

    @Test(description = "DELETE user should return 204 No Content")
    public void deleteUserReturns204() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .delete("/users/2")
                .then()
                .statusCode(204);
    }
}
