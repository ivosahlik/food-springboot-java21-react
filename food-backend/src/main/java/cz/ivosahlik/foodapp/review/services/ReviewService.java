package cz.ivosahlik.foodapp.review.services;

import cz.ivosahlik.foodapp.response.Response;
import cz.ivosahlik.foodapp.review.dtos.ReviewDTO;

import java.util.List;

public interface ReviewService {
    Response<ReviewDTO> createReview(ReviewDTO reviewDTO);
    Response<List<ReviewDTO>> getReviewsForMenu(Long menuId);
    Response<Double> getAverageRating(Long menuId);
}
