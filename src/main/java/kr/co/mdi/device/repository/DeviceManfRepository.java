package kr.co.mdi.device.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kr.co.mdi.device.entity.DeviceManfEntity;

public interface DeviceManfRepository extends JpaRepository<DeviceManfEntity, String> {
    DeviceManfEntity findByManfDevice(String manfDevice);
}
