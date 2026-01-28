package kr.co.mdi.device.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.dto.ManfStatDTO;
import kr.co.mdi.device.dto.BrandCountDTO;

@Repository
public interface DeviceRepository extends JpaRepository<DeviceEntity, Integer> {

    // 이름 검색
    List<DeviceEntity> findByNameDeviceContaining(String nameDevice);

    // CPU 이름으로 검색 (연관관계 통해 접근)
    List<DeviceEntity> findByCpu_NameCpu(String cpuName);

    // 제조사 이름으로 검색
    List<DeviceEntity> findByDeviceManf_ManfDevice(String manfDevice);

    // CPU ID로 검색
    List<DeviceEntity> findByCpu_IdCpu(int idCpu);

    // 타입 코드로 검색
    List<DeviceEntity> findByDeviceType_DeviceTypeCode(String typeCode);

    // 출시년도 검색
    List<DeviceEntity> findByReleaseDevice(int releaseYear);

    // 인기 디바이스 (choice_device > 5 같은 조건)
    List<DeviceEntity> findByChoiceDeviceGreaterThan(int threshold);

    // CPU + 제조사 조건 검색
    List<DeviceEntity> findByCpu_IdCpuAndDeviceManf_ManfDevice(int idCpu, String manfDevice);

    // 제조사별 디바이스 분포 (Projection DTO)
    @Query("SELECT new kr.co.mdi.device.dto.ManfStatDTO(d.deviceManf.manfDevice, COUNT(d)) " +
           "FROM DeviceEntity d GROUP BY d.deviceManf.manfDevice")
    List<ManfStatDTO> getDeviceManufacturerDistribution();

    // 특정 CPU 이름 기준 제조사별 디바이스 수 (Projection DTO)
    @Query("SELECT new kr.co.mdi.device.dto.BrandCountDTO(d.deviceManf.manfDevice, COUNT(d)) " +
           "FROM DeviceEntity d WHERE d.cpu.nameCpu = :cpuName GROUP BY d.deviceManf.manfDevice")
    List<BrandCountDTO> getDeviceCountByBrand(@Param("cpuName") String cpuName);
}
