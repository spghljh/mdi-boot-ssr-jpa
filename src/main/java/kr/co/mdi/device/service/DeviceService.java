package kr.co.mdi.device.service;

import java.util.List;

import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.dto.ManfStatDTO;
import kr.co.mdi.device.dto.BrandCountDTO;

public interface DeviceService {

    int getTotalDeviceCount();

    List<DeviceEntity> getDeviceList();

    DeviceEntity getDeviceById(Integer deviceId);

    List<DeviceEntity> getDevicesByCpuName(String cpuName);

    List<DeviceEntity> getDeviceListByName(String nameDevice);

    List<DeviceEntity> getHotDeviceList();

    List<DeviceEntity> getDeviceListByManufacturer(String manfDevice);

    List<DeviceEntity> getDeviceListByCpuId(int idCpu);

    List<ManfStatDTO> getDeviceManufacturerDistribution();

    List<DeviceEntity> getDeviceListByType(String typeCode);

    List<DeviceEntity> getDeviceListByReleaseYear(int releaseYear);

    List<DeviceEntity> getDeviceListByCpuAndManf(int idCpu, String manfDevice);

    List<BrandCountDTO> getDeviceCountByBrand(String cpuName);
}
