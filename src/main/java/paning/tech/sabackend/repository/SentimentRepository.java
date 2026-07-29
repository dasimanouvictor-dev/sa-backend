package paning.tech.sabackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import paning.tech.sabackend.entites.Sentiment;
import paning.tech.sabackend.enumeration.TypeSentiment;

import java.util.List;

public interface SentimentRepository extends JpaRepository<Sentiment, Integer> {
    List<Sentiment> findByType(@Param("type") TypeSentiment type);
}
