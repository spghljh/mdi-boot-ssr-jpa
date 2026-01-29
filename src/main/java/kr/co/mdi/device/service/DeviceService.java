package kr.co.mdi.device.service;

import java.util.List;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.entity.ManfStatEntity;

public interface DeviceService {

    int getTotalDeviceCount();

    List<DeviceEntity> getDeviceList();

    DeviceEntity getDeviceById(Integer deviceId);

    // CPU 이름으로 디바이스 조회
    List<DeviceEntity> getDevicesByCpuName(String cpuName);

    // 디바이스 이름 검색
    List<DeviceEntity> getDeviceListByName(String nameDevice);

    // 인기 디바이스 Top10
    List<DeviceEntity> getHotDeviceList();

    // 제조사 이름으로 검색
    List<DeviceEntity> getDeviceListByManufacturer(String manfDevice);

    // CPU ID로 검색
    List<DeviceEntity> getDeviceListByCpuId(int idCpu);

    // 제조사별 분포 통계
    List<ManfStatEntity> getDeviceManufacturerDistribution();

    // 타입 코드로 검색
    List<DeviceEntity> getDeviceListByType(String typeCode);

    // 출시년도 검색
    List<DeviceEntity> getDeviceListByReleaseYear(int releaseYear);

    // CPU ID + 제조사 이름 복합 검색
    List<DeviceEntity> getDeviceListByCpuAndManf(int idCpu, String manfDevice);
}
