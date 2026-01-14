package com.studyboard.service;

import com.studyboard.entity.Listing;
import com.studyboard.entity.Listing.ListingStatus;
import com.studyboard.entity.Subject;
import com.studyboard.repository.ListingRepository;
import com.studyboard.repository.SubjectRepository;
import com.studyboard.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Listing entity.
 * Handles business logic for listing operations including subject associations.
 */
@Service
@Transactional
public class ListingService implements IListingService {

    private final ListingRepository listingRepository;
    private final SubjectRepository subjectRepository;

    /**
     * Creates a new ListingService with the given repositories.
     *
     * @param listingRepository repository used to access listing data
     * @param subjectRepository repository used to access subject data
     */
    public ListingService(ListingRepository listingRepository, SubjectRepository subjectRepository) {
        this.listingRepository = listingRepository;
        this.subjectRepository = subjectRepository;
    }

    /**
     * Creates a new listing.
     *
     * @param listing the listing to create
     * @return the created listing
     * @throws IllegalArgumentException if tutor not found or validation fails
     */
    public Listing createListing(Listing listing) {
        if (listing.getTutor() == null) {
            throw new IllegalArgumentException(ErrorMessages.TUTOR_REQUIRED_FOR_LISTING);
        }
        return listingRepository.save(listing);
    }

    /**
     * Finds a listing by ID.
     *
     * @param id the listing ID
     * @return an Optional containing the listing if found
     */
    @Transactional(readOnly = true)
    public Optional<Listing> findById(Long id) {
        return listingRepository.findById(id);
    }

    /**
     * Finds all listings.
     *
     * @return a list of all listings
     */
    @Transactional(readOnly = true)
    public List<Listing> findAll() {
        return listingRepository.findAll();
    }

    /**
     * Finds all listings by tutor ID.
     *
     * @param tutorId the tutor ID
     * @return a list of listings for the specified tutor
     */
    @Transactional(readOnly = true)
    public List<Listing> findByTutorId(Long tutorId) {
        return listingRepository.findByTutorId(tutorId);
    }

    /**
     * Finds all listings by status.
     *
     * @param status the listing status
     * @return a list of listings with the specified status
     */
    @Transactional(readOnly = true)
    public List<Listing> findByStatus(ListingStatus status) {
        return listingRepository.findByStatus(status);
    }

    /**
     * Finds all listings with price less than or equal to the specified amount.
     *
     * @param maxPrice the maximum price
     * @return a list of listings matching the criteria
     */
    @Transactional(readOnly = true)
    public List<Listing> findByMaxPrice(BigDecimal maxPrice) {
        return listingRepository.findByPriceLessThanEqual(maxPrice);
    }

    /**
     * Finds all listings that teach the specified subject.
     *
     * @param subjectId the subject ID
     * @return a list of listings that include the specified subject
     */
    @Transactional(readOnly = true)
    public List<Listing> findBySubjectId(Long subjectId) {
        return listingRepository.findBySubjectId(subjectId);
    }

    /**
     * Adds a subject to a listing.
     *
     * @param listingId the listing ID
     * @param subjectId the subject ID to add
     * @throws IllegalArgumentException if listing or subject not found
     */
    public void addSubjectToListing(Long listingId, Long subjectId) {
        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.LISTING_NOT_FOUND));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND));

        if (listing.getSubjects().contains(subject)) {
            throw new IllegalArgumentException(ErrorMessages.SUBJECT_ALREADY_ADDED_TO_LISTING);
        }

        listing.getSubjects().add(subject);
        listingRepository.save(listing);
    }

    /**
     * Removes a subject from a listing.
     *
     * @param listingId the listing ID
     * @param subjectId the subject ID to remove
     * @throws IllegalArgumentException if listing or subject not found
     */
    public void removeSubjectFromListing(Long listingId, Long subjectId) {
        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.LISTING_NOT_FOUND));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND));

        listing.getSubjects().remove(subject);
        listingRepository.save(listing);
    }

    /**
     * Updates an existing listing.
     *
     * @param listing the listing to update
     * @return the updated listing
     * @throws IllegalArgumentException if listing not found
     */
    public Listing updateListing(Listing listing) {
        if (!listingRepository.existsById(listing.getId())) {
            throw new IllegalArgumentException(ErrorMessages.LISTING_NOT_FOUND);
        }
        return listingRepository.save(listing);
    }

    /**
     * Updates the status of a listing.
     *
     * @param listingId the listing ID
     * @param status the new status
     * @return the updated listing
     * @throws IllegalArgumentException if listing not found
     */
    public Listing updateListingStatus(Long listingId, ListingStatus status) {
        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.LISTING_NOT_FOUND));
        listing.setStatus(status);
        return listingRepository.save(listing);
    }

    /**
     * Deletes a listing by ID.
     *
     * @param id the listing ID
     * @throws IllegalArgumentException if listing not found
     */
    public void deleteListing(Long id) {
        if (!listingRepository.existsById(id)) {
            throw new IllegalArgumentException(ErrorMessages.LISTING_NOT_FOUND);
        }
        listingRepository.deleteById(id);
    }
}
