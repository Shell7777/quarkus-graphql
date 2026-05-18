package org.acme.resource;
import java.util.ArrayList;
import java.util.List;
import org.acme.dto.WordDTO;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/word")
public class WordResource {
 
  private List<String> words = new ArrayList<>();   

    @GET
    public List<String>  get() {
        System.out.println(this.words);
        return this.words;
    }

    @POST
    public boolean post(WordDTO word) {
        this.words.add(word.text()) ;
        return true;
    }
}
