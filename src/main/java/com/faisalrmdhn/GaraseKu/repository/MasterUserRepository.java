package com.faisalrmdhn.GaraseKu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.faisalrmdhn.GaraseKu.model.entity.MasterUser;

public interface MasterUserRepository extends JpaRepository<MasterUser, String> {

  @Query(value = """
      SELECT u
      FROM MasterUser u
      WHERE u.deletedAt IS NULL
        AND (
          LOWER(u.vusername) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(u.vemail) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(u.vphonenumber, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(u.vfullname, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR EXISTS (
              SELECT 1
              FROM u.roles r
              WHERE LOWER(r.vrolename) LIKE LOWER(CONCAT('%', :query, '%'))
                 OR LOWER(COALESCE(r.vroledesc, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          )
        )
      """, countQuery = """
      SELECT COUNT(u)
      FROM MasterUser u
      WHERE u.deletedAt IS NULL
        AND (
          LOWER(u.vusername) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(u.vemail) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(u.vphonenumber, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(u.vfullname, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR EXISTS (
              SELECT 1
              FROM u.roles r
              WHERE LOWER(r.vrolename) LIKE LOWER(CONCAT('%', :query, '%'))
                 OR LOWER(COALESCE(r.vroledesc, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          )
        )
      """)
  Page<MasterUser> searchUsers(@Param("query") String query, Pageable pageable);

  @Query("""
      SELECT DISTINCT u
      FROM MasterUser u
      LEFT JOIN FETCH u.roles
      WHERE u.vuserid IN :userIds
      """)
  List<MasterUser> findAllWithRolesByVuseridIn(@Param("userIds") List<String> userIds);

  @Query("SELECT u FROM MasterUser u WHERE u.vuserid = :vuserid")
  Optional<MasterUser> findById(@Param("vuserid") String vuserid);

  @EntityGraph(attributePaths = "settings")
  @Query("SELECT u FROM MasterUser u WHERE u.vuserid = :vuserid")
  Optional<MasterUser> findByIdWithSettings(@Param("vuserid") String vuserid);

  @EntityGraph(attributePaths = "roles")
  @Query("SELECT u FROM MasterUser u WHERE u.vuserid = :vuserid")
  Optional<MasterUser> findByIdWithRoles(@Param("vuserid") String vuserid);

  @Query("SELECT u FROM MasterUser u WHERE u.vusername = :vusername")
  Optional<MasterUser> findByVusername(@Param("vusername") String vusername);

  @EntityGraph(attributePaths = "roles")
  @Query("SELECT u FROM MasterUser u WHERE LOWER(u.vemail) = LOWER(:vemail)")
  Optional<MasterUser> findByVemail(@Param("vemail") String vemail);

  @EntityGraph(attributePaths = { "roles", "settings" })
  @Query("SELECT DISTINCT u FROM MasterUser u WHERE LOWER(u.vemail) = LOWER(:vemail)")
  Optional<MasterUser> findByVemailWithProfile(@Param("vemail") String vemail);

  @Query("SELECT DISTINCT u FROM MasterUser u JOIN u.roles r WHERE LOWER(r.vrolename) = LOWER(:role)")
  List<MasterUser> findByRole(@Param("role") String role);

  @Query("SELECT u FROM MasterUser u WHERE LOWER(u.vfullname) LIKE LOWER(CONCAT('%', :vfullname, '%'))")
  List<MasterUser> findByVfullname(@Param("vfullname") String vfullname);

  boolean existsByVusernameIgnoreCase(String vusername);

  boolean existsByVemailIgnoreCase(String vemail);

  @Query("SELECT COUNT(u) FROM MasterUser u")
  long countAll();
}