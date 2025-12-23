package com.example.medicalapi.config;

import com.example.medicalapi.entity.*;
import com.example.medicalapi.repository.*;
import java.time.LocalDateTime;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Données de démonstration (pour lancer rapidement).
 */
@Configuration
public class DataInitializer {

  @Bean
  CommandLineRunner seed(
      AppUserRepository userRepo,
      PatientRepository patientRepo,
      MedecinRepository medecinRepo,
      MedicamentRepository medicamentRepo,
      ConsultationRepository consultationRepo,
      PasswordEncoder encoder
  ) {
    return args -> {
      if (userRepo.count() == 0) {
        AppUser admin = new AppUser();
        admin.setUsername("admin");
        admin.setPasswordHash(encoder.encode("admin123"));
        admin.setRoles(Set.of(Role.ROLE_ADMIN));
        userRepo.save(admin);

        AppUser user = new AppUser();
        user.setUsername("user");
        user.setPasswordHash(encoder.encode("user123"));
        user.setRoles(Set.of(Role.ROLE_USER));
        userRepo.save(user);
      }

      if (patientRepo.count() == 0) {
        Patient p1 = new Patient();
        p1.setNom("Dupont");
        p1.setPrenom("Alice");
        p1.setNumeroSecuriteSociale("123-45-6789");
        patientRepo.save(p1);

        Patient p2 = new Patient();
        p2.setNom("Martin");
        p2.setPrenom("Bob");
        p2.setNumeroSecuriteSociale("987-65-4321");
        patientRepo.save(p2);
      }

      if (medecinRepo.count() == 0) {
        Medecin m1 = new Medecin();
        m1.setNom("Durand");
        m1.setPrenom("Claire");
        m1.setMatricule("MED-001");
        medecinRepo.save(m1);

        Medecin m2 = new Medecin();
        m2.setNom("Bernard");
        m2.setPrenom("David");
        m2.setMatricule("MED-002");
        medecinRepo.save(m2);
      }

      if (medicamentRepo.count() == 0) {
        Medicament a = new Medicament();
        a.setNom("Paracétamol");
        a.setDescription("Antalgique / antipyrétique");
        medicamentRepo.save(a);

        Medicament b = new Medicament();
        b.setNom("Ibuprofène");
        b.setDescription("Anti-inflammatoire non stéroïdien");
        medicamentRepo.save(b);
      }

      // on ne crée pas de consultation par défaut car la règle impose une date future
      if (consultationRepo.count() == 0) {
        // rien
      }
    };
  }
}
