package com.talentsphere.ReviewService.service;

import com.talentsphere.ReviewService.dto.CompanyDTO;
import com.talentsphere.ReviewService.entity.Review;
import com.talentsphere.ReviewService.exceptions.ReviewNotFoundException;
import com.talentsphere.ReviewService.external.CompanyClient;
import com.talentsphere.ReviewService.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ReviewServiceImpl implements ReviewService{
    private ReviewRepository repo;
    private CompanyClient companyClient;
    public ReviewServiceImpl(ReviewRepository repo,CompanyClient companyClient){
        this.repo=repo;
        this.companyClient=companyClient;
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
        CompanyDTO company = companyClient.getCompany(companyId);
        try{
            if(company != null && review !=null){
                review.setCompanyId(companyId);
                repo.save(review);
                return true;
            }
            else{
                return false;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review> allReviews = repo.findByCompanyId(companyId);
        return allReviews;
    }

    @Override
    public Review getReview(Long companyId, Long reviewId) {
        List<Review> reviews = repo.findByCompanyId(companyId);
        return reviews.stream().filter((review) -> review.getId().equals(reviewId))
                .findFirst()
                .orElseThrow(()->new ReviewNotFoundException("Review with id "+reviewId + "doesn't exist"));
    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
        List<Review> reviews = repo.findByCompanyId(companyId);
        Review actualReview = reviews.stream().filter((review)->review.getId().equals(reviewId)).findFirst()
                .orElse(null);
        if(actualReview != null){
            actualReview.setTitle(updatedReview.getTitle());
            actualReview.setDescription(updatedReview.getDescription());
            actualReview.setRating(updatedReview.getRating());
            actualReview.setCompanyId(companyId);
            repo.save(actualReview);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {
        Review review = getReview(companyId,reviewId);
        if(review!=null){
            repo.delete(review);
            return true;
        }
        return false;
    }
}
