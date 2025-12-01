package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.RatingRequest;
import id.infrafix.infrastruktur.dto.RatingResponse;
import id.infrafix.infrastruktur.model.Rating;
import id.infrafix.infrastruktur.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;

    public RatingResponse createRating(RatingRequest ratingRequest) {
        Rating rating = new Rating();
        rating.setScore(ratingRequest.getScore());
        rating.setComment(ratingRequest.getComment());
        Rating savedRating = ratingRepository.save(rating);
        return mapToRatingResponse(savedRating);
    }

    public Page<RatingResponse> getAllRatings(Pageable pageable) {
        return ratingRepository.findAll(pageable)
                .map(this::mapToRatingResponse);
    }

    public List<RatingResponse> getAllRatings() {
        List<Rating> ratings = ratingRepository.findAll();
        return ratings.stream()
                .map(this::mapToRatingResponse)
                .collect(Collectors.toList());
    }

    public RatingResponse getRatingById(Long id) {
        Rating rating = ratingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rating not found with id: " + id));
        return mapToRatingResponse(rating);
    }

    public RatingResponse updateRating(Long id, RatingRequest ratingRequest) {
        Rating rating = ratingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rating not found with id: " + id));

        rating.setScore(ratingRequest.getScore());
        rating.setComment(ratingRequest.getComment());

        Rating updatedRating = ratingRepository.save(rating);
        return mapToRatingResponse(updatedRating);
    }

    public void deleteRating(Long id) {
        ratingRepository.deleteById(id);
    }

    private RatingResponse mapToRatingResponse(Rating rating) {
        return new RatingResponse(rating.getRatingId(), rating.getScore(), rating.getComment(), rating.getCreatedAt());
    }
}
