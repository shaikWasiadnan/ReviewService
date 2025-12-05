package com.talentsphere.ReviewService.controller;

import com.talentsphere.ReviewService.entity.Review;
import com.talentsphere.ReviewService.service.ReviewService;
import com.talentsphere.ReviewService.service.ReviewServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("companies/{companyId}/reviews")
public class ReviewController {
    private ReviewService service;
    public ReviewController(ReviewService service){
        this.service=service;
    }
    @PostMapping
    public ResponseEntity<String> createReview(@PathVariable Long companyId,@RequestBody Review review){
        boolean reviewCreation = service.createReview(companyId,review);
        if(reviewCreation){
            return new ResponseEntity<>("Review Created successfully",HttpStatus.CREATED);
        }
        else{
            return new ResponseEntity<>("Internal server error",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyId){
         return new ResponseEntity<>(service.getAllReviews(companyId),HttpStatus.OK);
    }
    @GetMapping("/{reviewId}")
    public ResponseEntity<Review> getReview(@PathVariable Long companyId,@PathVariable Long reviewId){
        return new ResponseEntity<>(service.getReview(companyId,reviewId),HttpStatus.OK);
    }
    @PutMapping("/{reviewId}")
    public ResponseEntity<?> updateReview(@PathVariable Long companyId,@PathVariable Long reviewId,
                                          @RequestBody Review review){
        boolean reviewUpdated = service.updateReview(companyId,reviewId,review);
        if(reviewUpdated){
            return new ResponseEntity<>("Review has been updated successfully",HttpStatus.OK);
        }
        return new ResponseEntity<>("Some internal server occured",HttpStatus.BAD_REQUEST);
    }
    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> deleteReview(@PathVariable Long companyId,@PathVariable Long reviewId){
        boolean reviewDeleted = service.deleteReview(companyId,reviewId);
        if(reviewDeleted){
            return new ResponseEntity<>("Review deleted successfully",HttpStatus.OK);
        }
        return new ResponseEntity<>("Some internal server occured",HttpStatus.BAD_REQUEST);
    }



}
