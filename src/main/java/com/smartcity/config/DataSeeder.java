package com.smartcity.config;

import com.smartcity.entity.*;
import com.smartcity.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PublicServiceRepository publicServiceRepository;

	@Autowired
	private InfrastructureRepository infrastructureRepository;

	@Autowired
	private AmenityRepository amenityRepository;

	@Autowired
	private IssueRepository issueRepository;

	@Autowired
	private FeedbackRepository feedbackRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) {

		// ── USERS ──────────────────────────────────────────
		if (userRepository.count() == 0) {

			userRepository.save(User.builder().name("admin").email("admin@smartcity.com")
					.password(passwordEncoder.encode("admin123")).role(User.Role.ADMIN).build());

			userRepository.save(User.builder().name("user").email("user@smartcity.com")
					.password(passwordEncoder.encode("user123")).role(User.Role.USER).build());

			System.out.println("✅ Users seeded");
		}

		// ── PUBLIC SERVICES ────────────────────────────────
		if (publicServiceRepository.count() == 0) {

			publicServiceRepository.save(PublicService.builder().name("City Public Library").category("Education")
					.description("Main public library with extensive book collection").contact("(555) 123-4567")
					.operatingHours("Mon-Sat: 9AM-8PM").status(PublicService.Status.OPERATIONAL).build());

			publicServiceRepository.save(PublicService.builder().name("Community Health Center").category("Healthcare")
					.description("Primary healthcare facility").contact("(555) 234-5678").operatingHours("24/7")
					.status(PublicService.Status.OPERATIONAL).build());

			System.out.println("✅ Public Services seeded");
		}

		// ── INFRASTRUCTURE ────────────────────────────────
		if (infrastructureRepository.count() == 0) {

			infrastructureRepository.save(Infrastructure.builder().name("Main Street Bridge").type("Bridge")
					.location("Downtown").infraCondition(Infrastructure.InfraCondition.GOOD)
					.lastInspected(LocalDate.of(2026, 1, 15)).details("Minor repairs needed").build());

			infrastructureRepository.save(Infrastructure.builder().name("Water Treatment Plant").type("Water Facility")
					.location("Industrial Area").infraCondition(Infrastructure.InfraCondition.EXCELLENT)
					.lastInspected(LocalDate.of(2026, 2, 10)).details("Fully operational").build());

			System.out.println("✅ Infrastructure seeded");
		}

		// ── AMENITIES ─────────────────────────────────────
		if (amenityRepository.count() == 0) {

			amenityRepository.save(Amenity.builder().name("Riverside Park").category("Recreation")
					.description("Park with walking trails").address("River Road").rating(4.5).accessible(true)
					.build());

			amenityRepository.save(
					Amenity.builder().name("City Sports Complex").category("Sports").description("Multi-sport facility")
							.address("Athletic Drive").rating(4.2).accessible(true).build());

			System.out.println("✅ Amenities seeded");
		}

		// ── ISSUES ───────────────────────────────────────
		if (issueRepository.count() == 0) {

			issueRepository.save(Issue.builder().type("Road").title("Pothole Issue").location("Main Street")
					.description("Large pothole").reportedBy("John").issueStatus(Issue.IssueStatus.IN_PROGRESS)
					.build());

			issueRepository.save(Issue.builder().type("Electric").title("Street Light Problem").location("2nd Avenue")
					.description("Lights not working").reportedBy("Jane").issueStatus(Issue.IssueStatus.PENDING)
					.build());

			System.out.println("✅ Issues seeded");
		}

		// ── FEEDBACK ─────────────────────────────────────
		if (feedbackRepository.count() == 0 && amenityRepository.count() > 0) {

			List<Amenity> amenities = amenityRepository.findAll();

			if (amenities.size() >= 2) {

				feedbackRepository.save(Feedback.builder().amenity(amenities.get(0)).rating(5)
						.comment("Excellent place!").name("Sarah").build());

				feedbackRepository.save(Feedback.builder().amenity(amenities.get(1)).rating(4)
						.comment("Very good facilities").name("Mike").build());

				System.out.println("✅ Feedback seeded");
			}
		}

		System.out.println("🚀 Smart City DB Seeding Complete!");
	}
}