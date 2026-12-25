package StepDefinition;

import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

    @Before("@DeletePlace")

    public void beforeScenario() throws IOException {
        //execute this code only placeid is null
        //write code that will give you place id

        StepDefination m = new StepDefination();
        if (StepDefination.place_id==null)
        {
        m.add_place_payload_with("Fiona","Marathi","9370088496","wwwe.google.com");
        m.user_calls_with_http_request("AddPlaceAPI","POST");

        m.verify_that_place_id_created_maps_to_using("Fiona","getPlaceAPI");
            System.out.println("Place ID generated: "
                    + StepDefination.place_id);

        }
    }
}
