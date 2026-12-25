package StepDefinition;

import Resourses.APIResources;
import Resourses.TestDataBuild;
import Resourses.Utility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.Addplace;
import pojo.location;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class StepDefination extends Utility {

    RequestSpecification giv;
    ResponseSpecification res;
    Response Response;
    TestDataBuild testdata= new TestDataBuild();
   static String place_id;

    @Given("Add Place Payload with {string} {string} {string} {string}")
    public void add_place_payload_with(String Name, String Language, String Phone_number, String Website) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        giv=given().spec(requestSpecification()).body(testdata.AddPlacePayload(Name,Language,Phone_number,Website));
    }
    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String resources,String method) {


        // Write code here that turns the phrase above into concrete actions
        APIResources Apiresource=APIResources.valueOf(resources);
        Apiresource.getResources();

        if(method.equalsIgnoreCase("POST"))
            Response = giv.when().post(Apiresource.getResources());
        else if (method.equalsIgnoreCase("GET"))
            Response = giv.when().get(Apiresource.getResources());
    }
    @Then("the API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(Integer int1) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(200, Response.getStatusCode());
    }
    @Then("{string} in response body is {string}")
    public void in_response_body_is(String KeyValue, String ExpectedValue) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(getJasonPath(Response,KeyValue),ExpectedValue);
    }
    @Then("verify that place_id created maps to {string} using {string}")
    public void verify_that_place_id_created_maps_to_using(String ExpectedName, String resource) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        place_id=getJasonPath(Response,"place_id");
        giv=given().spec(requestSpecification()).queryParam("place_id",place_id);
        user_calls_with_http_request(resource,"GET");
        String ActualName=getJasonPath(Response,"name");
        System.out.println("Expected Name: " + ExpectedName);
        System.out.println("Actual Name: " + ActualName);
        assertEquals(ExpectedName,ActualName);
    }

    @Given("Delete Place Payload")
    public void delete_place_payload() throws IOException {

        System.out.println("Place ID used for deletion: " + place_id);
        giv=given().spec(requestSpecification()).body(testdata.DeletePlacePayload(place_id));
    }
}
