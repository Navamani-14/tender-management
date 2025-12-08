package com.example.wings1.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.wings1.dto.BiddingRequestDTO;
import com.example.wings1.model.BiddingModel;
import com.example.wings1.service.BiddingService;

@RestController
@RequestMapping("/bidding")
public class BiddingController {

    @Autowired
    private BiddingService biddingService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('BIDDER')")
    public ResponseEntity<Object> postBidding(@RequestBody BiddingRequestDTO biddingModel, Authentication auth) {
        return biddingService.postBidding(biddingModel,auth);
    }

    @GetMapping("/list")
    @PreAuthorize("hasAnyRole('BIDDER', 'APPROVER')")
    public ResponseEntity<Object> getBidding(@RequestParam(name="bidAmount", required = true)  double bidAmount, Authentication auth) {
        return biddingService.getBidding(bidAmount,auth);
    }

    @PatchMapping("/update/{id}")
    @PreAuthorize("hasRole('APPROVER')")
    public ResponseEntity<Object> updateBidding( @PathVariable int id, @RequestBody BiddingModel biddingModel, Authentication auth) {
        return biddingService.updateBidding(id,biddingModel, auth);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('BIDDER','APPROVER')")
    public ResponseEntity<Object> deleteBidding(@PathVariable int id, Authentication auth) {
        return biddingService.deleteBidding(id,auth);
    }

}
