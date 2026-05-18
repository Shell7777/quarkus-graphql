package org.acme.resource;

import java.util.ArrayList;
import java.util.List;

import org.acme.dto.WordDTO;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {
    private List<String> words ;   
    GreetingResource(){
        this.words = new ArrayList<>();
    }

    @GET
    public List<String>  get() {
        System.out.println(this.words);
        return this.words;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public boolean post(@Valid WordDTO word) {
        this.words.add(word.text()) ;
        return true;
    }
}
