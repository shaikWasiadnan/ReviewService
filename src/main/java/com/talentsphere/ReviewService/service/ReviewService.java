package com.talentsphere.ReviewService.service;

import com.talentsphere.ReviewService.entity.Review;

import java.util.List;

public interface ReviewService {

    boolean createReview(Long companyId, Review review);
    List<Review> getAllReviews(Long companyId);
    Review getReview(Long companyId,Long reviewId);
    boolean updateReview(Long companyId,Long reviewId,Review updatedReview);
    boolean deleteReview(Long companyId,Long reviewId);
}
