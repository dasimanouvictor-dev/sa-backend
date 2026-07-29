package paning.tech.sabackend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import paning.tech.sabackend.entites.Sentiment;
import paning.tech.sabackend.enumeration.TypeSentiment;
import paning.tech.sabackend.service.SentimentService;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import static org.springframework.util.MimeTypeUtils.*;

@RestController
@RequestMapping(path = "sentiment")
public class SentimentController {

    private SentimentService sentimentService;

    public  SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public void creer(@RequestBody Sentiment sentiment) {
        this.sentimentService.creer(sentiment);
    }

    @GetMapping( produces = APPLICATION_JSON_VALUE)
    public List<Sentiment> rechercher(@RequestParam(required = false) TypeSentiment type) {
        return this.sentimentService.rechercher(type);
    }

    @DeleteMapping(path = "{id}")
    public void supprimer(@PathVariable Integer id) {
        this.sentimentService.supprimer(id);
    }

}
