package com.faisalrmdhn.GaraseKu.seeder;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.LinkedHashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;
import com.faisalrmdhn.GaraseKu.model.entity.MasterUser;
import com.faisalrmdhn.GaraseKu.repository.MasterRoleRepository;
import com.faisalrmdhn.GaraseKu.repository.MasterUserRepository;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class UserSeeder implements CommandLineRunner {

  private static final Logger LOGGER = LoggerFactory.getLogger(UserSeeder.class);
  private final PasswordEncoder passwordEncoder;
  private final MasterUserRepository masterUserRepository;
  private final MasterRoleRepository masterRoleRepository;
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");
  private static final String DEFAULT_ROLE = "super_admin";

  public UserSeeder(PasswordEncoder passwordEncoder, MasterUserRepository masterUserRepository,
      MasterRoleRepository masterRoleRepository) {
    this.passwordEncoder = passwordEncoder;
    this.masterUserRepository = masterUserRepository;
    this.masterRoleRepository = masterRoleRepository;
  }

  @Override
  public void run(String... args) throws Exception {
    loadData();
  }

  private final void loadData() {
    LOGGER.info("Loading initial data for users and roles...");

    if (masterUserRepository.count() == 0) {
      LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);
      MasterRole defaultRole = masterRoleRepository.findByVroleNameIgnoreCase(DEFAULT_ROLE)
          .orElseGet(() -> createDefaultRole(now));

      MasterUser superAdmin = new MasterUser();
      superAdmin.setVusername("superadmin");
      superAdmin.setVemail("superadmin@example.com");
      superAdmin.setVphoneNumber("08123456789");
      superAdmin.setVpassword(passwordEncoder.encode("password"));
      superAdmin.setVfullname("Super Admin");
      superAdmin.setRoles(new LinkedHashSet<>(Set.of(defaultRole)));
      masterUserRepository.save(superAdmin);
      LOGGER.info("Super admin user created successfully.");
    }
  }

  private MasterRole createDefaultRole(LocalDateTime now) {
    MasterRole role = new MasterRole();
    role.setVroleName(DEFAULT_ROLE);
    role.setVroleDesc("Default role for super admin");
    role.setCreatedBy("SYSTEM");
    role.setCreatedAt(now);
    return masterRoleRepository.save(role);
  }

}
