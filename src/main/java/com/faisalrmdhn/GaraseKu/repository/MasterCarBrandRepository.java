package com.faisalrmdhn.GaraseKu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.faisalrmdhn.GaraseKu.model.entity.MasterCarBrand;

public interface MasterCarBrandRepository extends JpaRepository<MasterCarBrand, String> {
  @Query(value = """
      SELECT DISTINCT cb
      FROM MasterCarBrand cb
      WHERE cb.deletedAt IS NULL
        AND (
          LOWER(cb.vbrandName) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(cb.vbrandCode, '')) LIKE LOWER(CONCAT('%', :query, '%'))
        )
      """, countQuery = """
      SELECT COUNT(DISTINCT cb)
      FROM MasterCarBrand cb
      WHERE cb.deletedAt IS NULL
        AND (
          LOWER(cb.vbrandName) LIKE LOWER(CONCAT('%', :query, '%'))
          OR LOWER(COALESCE(cb.vbrandCode, '')) LIKE LOWER(CONCAT('%', :query, '%'))
        )
      """)
  Page<MasterCarBrand> searchCarBrands(@Param("query") String query, Pageable pageable);

  @Query("SELECT cb FROM MasterCarBrand cb WHERE cb.vbrandId IN :vbrandIds AND cb.deletedAt IS NULL")
  List<MasterCarBrand> findAllByVbrandIdIn(List<String> vbrandIds);

  @Query("SELECT cb FROM MasterCarBrand cb WHERE cb.vbrandId = :vbrandId AND cb.deletedAt IS NULL")
  Optional<MasterCarBrand> findByVbrandId(@Param("vbrandId") String vbrandId);

  @Query("SELECT cb FROM MasterCarBrand cb WHERE LOWER(cb.vbrandCode) = LOWER(:vbrandCode) AND cb.deletedAt IS NULL")
  Optional<MasterCarBrand> findByVbrandCodeIgnoreCase(@Param("vbrandCode") String vbrandCode);

  @Query("SELECT cb FROM MasterCarBrand cb WHERE LOWER(cb.vbrandName) = LOWER(:vbrandName) AND cb.deletedAt IS NULL")
  Optional<MasterCarBrand> findByVbrandNameIgnoreCase(@Param("vbrandName") String vbrandName);

  @Query("SELECT cb FROM MasterCarBrand cb WHERE cb.deletedAt IS NULL ORDER BY cb.vbrandName ASC")
  List<MasterCarBrand> findAllActiveRecordsOrderByVbrandNameAsc();

  @Query("SELECT cb FROM MasterCarBrand cb WHERE cb.active = true AND cb.deletedAt IS NULL ORDER BY cb.vbrandName ASC")
  List<MasterCarBrand> findAllActiveBrandsOrderByVbrandNameAsc();

  @Query("SELECT cb FROM MasterCarBrand cb WHERE cb.active = true AND cb.deletedAt IS NULL ORDER BY cb.vbrandName ASC")
  Page<MasterCarBrand> findAllActiveBrands(Pageable pageable);

  @Query("SELECT CASE WHEN COUNT(cb) > 0 THEN true ELSE false END FROM MasterCarBrand cb WHERE LOWER(cb.vbrandCode) = LOWER(:vbrandCode) AND cb.deletedAt IS NULL")
  boolean existsByVbrandCodeIgnoreCase(@Param("vbrandCode") String vbrandCode);

  @Query("SELECT CASE WHEN COUNT(cb) > 0 THEN true ELSE false END FROM MasterCarBrand cb WHERE LOWER(cb.vbrandName) = LOWER(:vbrandName) AND cb.deletedAt IS NULL")
  boolean existsByVbrandNameIgnoreCase(@Param("vbrandName") String vbrandName);

  @Query("SELECT COUNT(cb) FROM MasterCarBrand cb WHERE cb.deletedAt IS NULL")
  long countAll();

  @Query("SELECT COUNT(cb) FROM MasterCarBrand cb WHERE cb.active = true AND cb.deletedAt IS NULL")
  long countActive();
}
