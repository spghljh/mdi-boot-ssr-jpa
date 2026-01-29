package kr.co.mdi.device.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.entity.ManfStatEntity;

public interface ManfStatRepository extends JpaRepository<DeviceEntity, Integer> {

    @Query("SELECT new kr.co.mdi.device.entity.ManfStatEntity(b.manfDevice, COUNT(d)) " +
           "FROM DeviceEntity d JOIN d.deviceManf b " +
           "GROUP BY b.manfDevice ORDER BY b.manfDevice")
    List<ManfStatEntity> getDeviceManufacturerDistribution();
}
