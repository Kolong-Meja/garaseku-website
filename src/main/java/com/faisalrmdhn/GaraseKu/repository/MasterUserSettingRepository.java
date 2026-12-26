package com.faisalrmdhn.GaraseKu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.faisalrmdhn.GaraseKu.model.entity.MasterUserSetting;

public interface MasterUserSettingRepository extends JpaRepository<MasterUserSetting, String> {

  @Query("""
          SELECT us
          FROM MasterUserSetting us
          WHERE us.masterUser.vuserId = :vuserId
          ORDER BY us.vsettingKey ASC
      """)
  List<MasterUserSetting> findAllByMasterUser_VuserIdOrderByVsettingKeyAsc(
      String vuserId);

  @Query("SELECT us FROM MasterUserSetting us WHERE us.masterUser.vuserId = :vuserId AND us.vsettingKey = :vsettingkey")
  Optional<MasterUserSetting> findByMasterUser_VuserIdAndVsettingKey(String vuserId, String vsettingkey);

  @Query("SELECT CASE WHEN COUNT(us) > 0 THEN true ELSE false END FROM MasterUserSetting us WHERE us.masterUser.vuserId = :vuserId AND us.vsettingKey = :vsettingkey")
  boolean existsByMasterUser_VuserIdAndVsettingKey(String vuserId, String vsettingkey);

  long deleteByMasterUser_VuserIdAndVsettingKey(String vuserId, String vsettingkey);

  void deleteAllByMasterUser_VuserId(String vuserId);
}
