package kr.co.mdi.device.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import kr.co.mdi.device.entity.DeviceEntity;

public interface DeviceRepository extends JpaRepository<DeviceEntity, Integer> {

    // 디바이스 이름 검색
    List<DeviceEntity> findByNameDeviceContaining(String nameDevice);

    // 인기 디바이스 (choice_device > 0, 상위 10개)
    List<DeviceEntity> findTop10ByChoiceDeviceGreaterThanOrderByChoiceDeviceDesc(int minChoiceDevice);

    // CPU 이름으로 디바이스 조회 (DeviceEntity.cpu 관계 매핑 필요)
    List<DeviceEntity> findByCpu_NameCpu(String cpuName);

    // 제조사 이름으로 디바이스 조회 (DeviceEntity.deviceManf 관계 매핑 필요)
    List<DeviceEntity> findByDeviceManf_ManfDevice(String manfDevice);

    // CPU ID로 디바이스 조회
    List<DeviceEntity> findByCpu_IdCpu(int idCpu);

    // 타입 코드로 디바이스 조회
    List<DeviceEntity> findByDeviceType_DeviceTypeCode(String typeCode);

    // 출시년도 검색
    List<DeviceEntity> findByReleaseDevice(int releaseYear);

    // CPU ID + 제조사 이름 복합 검색
    List<DeviceEntity> findByCpu_IdCpuAndDeviceManf_ManfDevice(int idCpu, String manfDevice);
}
