package paning.tech.sabackend.service;

import org.springframework.stereotype.Service;
import paning.tech.sabackend.entites.Client;
import paning.tech.sabackend.entites.Sentiment;
import paning.tech.sabackend.enumeration.TypeSentiment;
import paning.tech.sabackend.repository.SentimentRepository;

import java.util.List;

@Service
public class SentimentService {

    private SentimentRepository sentimentRepository;
    private ClientService clientService;

    public SentimentService(SentimentRepository sentimentRepository,  ClientService clientService) {
        this.sentimentRepository = sentimentRepository;
        this.clientService = clientService;
    }

    public void creer(Sentiment sentiment) {
        Client clientDuSentiment = clientService.lireOuCreer(sentiment.getClient());
        sentiment.setClient(clientDuSentiment);

        //logique type de sentiment

        if (sentiment.getTexte().contains("pas")) {
            sentiment.setType(TypeSentiment.NEGATIF);
        } else {
            sentiment.setType(TypeSentiment.POSITIF);
        }

        this.sentimentRepository.save(sentiment);
    }

    public List<Sentiment> rechercher(TypeSentiment type) {
        if (type == null) {
            return this.sentimentRepository.findAll();
        } else {
            return this.sentimentRepository.findByType(type);
        }
    }

    public void supprimer(Integer id) {
        this.sentimentRepository.deleteById(id);
    }
}
