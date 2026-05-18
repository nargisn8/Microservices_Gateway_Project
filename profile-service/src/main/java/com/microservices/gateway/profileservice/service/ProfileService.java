package com.microservices.gateway.profileservice.service;

import com.microservices.gateway.profileservice.client.FeedbackClient;
import com.microservices.gateway.profileservice.dto.ProfileResponse;
import com.microservices.gateway.profileservice.model.Profile;
import com.microservices.gateway.profileservice.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final FeedbackClient feedbackClient; // Bayaq yaratdığın interfeys

    public ProfileResponse getProfileWithFeedbacks(Long profileId) {
        // 1. Bazadan profili axtarırıq
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profil tapılmadı!"));

        // 2. OpenFeign ilə Feedback servisindən rəyləri çəkirik
        List<Object> feedbacks = feedbackClient.getFeedbacksByUserId(profileId);



        // 3. Məlumatları birləşdirib DTO-ya yığırıq
        ProfileResponse response = new ProfileResponse();
        response.setId(profile.getId());
        response.setName(profile.getName());
        response.setEmail(profile.getEmail());
        response.setBio(profile.getBio());
        response.setFeedbacks(feedbacks); // Digər servisdən gələn rəylər bura oturdu

        return response;
    }

    // 1. CREATE - Yeni Profil Yaratmaq
    public Profile createProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    // 2. UPDATE - Mövcud Profili Yeniləmək
    public Profile updateProfile(Long id, Profile updatedProfile) {
        Profile existingProfile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Yenilənəcək profil tapılmadı!"));

        existingProfile.setName(updatedProfile.getName());
        existingProfile.setEmail(updatedProfile.getEmail());
        existingProfile.setBio(updatedProfile.getBio());

        return profileRepository.save(existingProfile);
    }

    // 3. DELETE - Profili Silmək
    public void deleteProfile(Long id) {
        Profile existingProfile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Silinəcək profil tapılmadı!"));
        profileRepository.delete(existingProfile);
    }
}