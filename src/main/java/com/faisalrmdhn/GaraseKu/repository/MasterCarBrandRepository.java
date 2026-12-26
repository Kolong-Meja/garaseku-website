package com.faisalrmdhn.GaraseKu.repository;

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
}
