package kr.co.mdi.device.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kr.co.mdi.device.entity.DeviceTypeEntity;

public interface DeviceTypeRepository extends JpaRepository<DeviceTypeEntity, String> {
    DeviceTypeEntity findByTypeDevice(String typeDevice);
}
