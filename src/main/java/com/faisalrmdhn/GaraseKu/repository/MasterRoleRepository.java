package com.faisalrmdhn.GaraseKu.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;

public interface MasterRoleRepository extends JpaRepository<MasterRole, String> {
  @Query(value = """
      SELECT r
      FROM MasterRole r
      WHERE r.deletedAt IS NULL
        AND (
          LOWER(r.vroleName) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(r.vroleDesc, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR EXISTS (
              SELECT u.vuserId
              FROM MasterUser u
              JOIN u.roles ur
              WHERE ur = r
              AND (
                  LOWER(u.vusername) LIKE LOWER(CONCAT('%', :query, '%'))
                  OR LOWER(u.vemail) LIKE LOWER(CONCAT('%', :query, '%'))
                  OR LOWER(COALESCE(u.vfullname, '')) LIKE LOWER(CONCAT('%', :query, '%'))
              )
          )
        )
      """, countQuery = """
      SELECT COUNT(r)
      FROM MasterRole r
      WHERE r.deletedAt IS NULL
        AND (
          LOWER(r.vroleName) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(r.vroleDesc, '')) LIKE LOWER(CONCAT('%', :query, '%'))
          OR EXISTS (
              SELECT u.vuserId
              FROM MasterUser u
              JOIN u.roles ur
              WHERE ur = r
              AND (
                  LOWER(u.vusername) LIKE LOWER(CONCAT('%', :query, '%'))
                  OR LOWER(u.vemail) LIKE LOWER(CONCAT('%', :query, '%'))
                  OR LOWER(COALESCE(u.vfullname, '')) LIKE LOWER(CONCAT('%', :query, '%'))
              )
          )
        )
      """)
  Page<MasterRole> searchRoles(
      @Param("query") String query,
      Pageable pageable);

  @Query("""
          SELECT DISTINCT r
          FROM MasterRole r
          LEFT JOIN FETCH r.users
          WHERE r.vroleId IN :roleIds
      """)
  List<MasterRole> findAllWithUsersByVroleIdIn(
      @Param("roleIds") Collection<String> roleIds);

  @Query("SELECT r FROM MasterRole r WHERE r.vroleId = :vroleId")
  Optional<MasterRole> findByVroleId(String vroleId);

  @Query("SELECT r FROM MasterRole r LEFT JOIN FETCH r.users WHERE r.vroleId = :vroleId")
  Optional<MasterRole> findByIdWithUsers(String vroleId);

  @Query("SELECT r FROM MasterRole r LEFT JOIN FETCH r.users ORDER BY r.vroleName ASC")
  List<MasterRole> findAllWithUsersByOrderByVroleNameAsc();

  @Query("SELECT r FROM MasterRole r WHERE LOWER(r.vroleName) = LOWER(:vroleName)")
  Optional<MasterRole> findByVroleNameIgnoreCase(String vroleName);

  @Query("""
          SELECT DISTINCT r
          FROM MasterRole r
          JOIN r.users u
          WHERE LOWER(u.vusername) = LOWER(:username)
      """)
  List<MasterRole> findByUsers_VusernameIgnoreCase(
      @Param("username") String username);

  boolean existsByVroleNameIgnoreCase(String vroleName);

  @Query("SELECT COUNT(r) FROM MasterRole r")
  long countAll();

}
