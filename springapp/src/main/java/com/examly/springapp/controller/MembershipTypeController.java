package com.examly.springapp.controller;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService membershipTypeService;
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType created = membershipTypeService.createMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        MembershipType updated = membershipTypeService.updateMembershipType(id, membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        List<MembershipType> membershipTypes = membershipTypeService.getAllMembershipTypes();
        return ResponseEntity.ok(membershipTypes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        MembershipType membershipType = membershipTypeService.getMembershipTypeById(id);
        return ResponseEntity.ok(membershipType);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> membershipTypes = membershipTypeService.getMembershipTypesByName(name);
        if (membershipTypes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(membershipTypes);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> membershipTypes = membershipTypeService.getMembershipTypesByPriceRange(min, max);
        return ResponseEntity.ok(membershipTypes);
    }
    
    @GetMapping("/duration-greater/{months}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer months) {
        List<MembershipType> membershipTypes = membershipTypeService.getMembershipTypesByDurationGreaterThan(months);
        if (membershipTypes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + months);
        }
        return ResponseEntity.ok(membershipTypes);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> membershipTypes = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (membershipTypes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(membershipTypes);
    }
}
