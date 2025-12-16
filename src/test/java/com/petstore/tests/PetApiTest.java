package com.petstore.tests;

import com.petstore.base.BaseTest;
import com.petstore.model.Pet;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.util.Arrays;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PetApiTest extends BaseTest {

    private Long petId;

    @Test(priority = 1)
    public void testCreateNewPet() {
        Pet newPet = new Pet();
        newPet.setId(12345L);
        newPet.setName("Buddy");
        newPet.setPhotoUrls(Arrays.asList("https://example.com/photo1.jpg"));
        newPet.setStatus("available");

        Response response = given()
                .spec(requestSpec)
                .body(newPet)
                .when()
                .post("/pet")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .contentType("application/json")
                .body("id", notNullValue())
                .body("name", equalTo("Buddy"))
                .body("status", equalTo("available"))
                .extract()
                .response();

        petId = response.jsonPath().getLong("id");
    }

    @Test(priority = 2, dependsOnMethods = "testCreateNewPet")
    public void testGetPetById() {
        given()
                .spec(requestSpec)
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(petId.intValue()))
                .body("name", equalTo("Buddy"))
                .body("status", equalTo("available"));
    }

    @Test(priority = 3, dependsOnMethods = "testGetPetById")
    public void testUpdatePet() {
        Pet updatedPet = new Pet();
        updatedPet.setId(petId);
        updatedPet.setName("Max");
        updatedPet.setPhotoUrls(Arrays.asList("https://example.com/photo2.jpg"));
        updatedPet.setStatus("sold");

        given()
                .spec(requestSpec)
                .body(updatedPet)
                .when()
                .put("/pet")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(petId.intValue()))
                .body("name", equalTo("Max"))
                .body("status", equalTo("sold"));
    }

    @Test(priority = 4)
    public void testFindPetsByStatus() {
        given()
                .spec(requestSpec)
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .contentType("application/json")
                .body("$", isA(java.util.List.class))
                .body("size()", greaterThan(0));
    }

    @Test(priority = 5, dependsOnMethods = "testUpdatePet")
    public void testDeletePet() {
        given()
                .spec(requestSpec)
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}")
                .then()
                .spec(responseSpec)
                .statusCode(200);
    }
    @Test(priority = 6, dependsOnMethods = "testDeletePet")
    public void testGetDeletedPet() {
        given()
                .spec(requestSpec)
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}")
                .then()
                .spec(responseSpec)
                .statusCode(404);
    }

    @Test(priority = 7)
    public void testGetPetWithInvalidId() {
        given()
                .spec(requestSpec)
                .pathParam("petId", "invalid")
                .when()
                .get("/pet/{petId}")
                .then()
                .spec(responseSpec)
                .statusCode(anyOf(equalTo(400), equalTo(404)));
    }

    @Test(priority = 8)
    public void testFindPetsByInvalidStatus() {
        given()
                .spec(requestSpec)
                .queryParam("status", "invalidstatus")
                .when()
                .get("/pet/findByStatus")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("$", isA(java.util.List.class))
                .body("size()", equalTo(0));
    }
}