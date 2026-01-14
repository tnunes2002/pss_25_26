package com.studyboard.service;

import com.studyboard.entity.Listing;
import com.studyboard.entity.Listing.ListingStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Listing entity operations.
 * Defines the contract for listing business logic including subject associations.
 */
public interface IListingService {

    /**
     * Creates a new listing.
     *
     * @param listing the listing to create
     * @return the created listing
     * @throws IllegalArgumentException if tutor not found or validation fails
     */
    Listing createListing(Listing listing);

    /**
     * Finds a listing by ID.
     *
     * @param id the listing ID
     * @return an Optional containing the listing if found
     */
    Optional<Listing> findById(Long id);

    /**
     * Finds all listings.
     *
     * @return a list of all listings
     */
    List<Listing> findAll();

    /**
     * Finds all listings by tutor ID.
     *
     * @param tutorId the tutor ID
     * @return a list of listings for the specified tutor
     */
    List<Listing> findByTutorId(Long tutorId);

    /**
     * Finds all listings by status.
     *
     * @param status the listing status
     * @return a list of listings with the specified status
     */
    List<Listing> findByStatus(ListingStatus status);

    /**
     * Finds all listings with price less than or equal to the specified amount.
     *
     * @param maxPrice the maximum price
     * @return a list of listings matching the criteria
     */
    List<Listing> findByMaxPrice(BigDecimal maxPrice);

    /**
     * Finds all listings that teach the specified subject.
     *
     * @param subjectId the subject ID
     * @return a list of listings that include the specified subject
     */
    List<Listing> findBySubjectId(Long subjectId);

    /**
     * Adds a subject to a listing.
     *
     * @param listingId the listing ID
     * @param subjectId the subject ID to add
     * @throws IllegalArgumentException if listing or subject not found
     */
    void addSubjectToListing(Long listingId, Long subjectId);

    /**
     * Removes a subject from a listing.
     *
     * @param listingId the listing ID
     * @param subjectId the subject ID to remove
     * @throws IllegalArgumentException if listing or subject not found
     */
    void removeSubjectFromListing(Long listingId, Long subjectId);

    /**
     * Updates an existing listing.
     *
     * @param listing the listing to update
     * @return the updated listing
     * @throws IllegalArgumentException if listing not found
     */
    Listing updateListing(Listing listing);

    /**
     * Updates the status of a listing.
     *
     * @param listingId the listing ID
     * @param status the new status
     * @return the updated listing
     * @throws IllegalArgumentException if listing not found
     */
    Listing updateListingStatus(Long listingId, ListingStatus status);

    /**
     * Deletes a listing by ID.
     *
     * @param id the listing ID
     * @throws IllegalArgumentException if listing not found
     */
    void deleteListing(Long id);
}
