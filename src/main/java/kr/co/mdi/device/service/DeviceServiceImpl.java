package kr.co.mdi.device.service;

import java.util.List;

import org.springframework.stereotype.Service;

import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.dto.ManfStatDTO;
import kr.co.mdi.device.dto.BrandCountDTO;
import kr.co.mdi.device.repository.DeviceRepository;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public int getTotalDeviceCount() {
        return (int) deviceRepository.count();
    }

    @Override
    public List<DeviceEntity> getDeviceList() {
        return deviceRepository.findAll();
    }

    @Override
    public DeviceEntity getDeviceById(Integer deviceId) {
        return deviceRepository.findById(deviceId).orElse(null);
    }

    @Override
    public List<DeviceEntity> getDevicesByCpuName(String cpuName) {
        return deviceRepository.findByCpu_NameCpu(cpuName);
    }

    @Override
    public List<DeviceEntity> getDeviceListByName(String nameDevice) {
        return deviceRepository.findByNameDeviceContaining(nameDevice);
    }

    @Override
    public List<DeviceEntity> getHotDeviceList() {
        return deviceRepository.findByChoiceDeviceGreaterThan(5); // 예시 threshold
    }

    @Override
    public List<DeviceEntity> getDeviceListByManufacturer(String manfDevice) {
        return deviceRepository.findByDeviceManf_ManfDevice(manfDevice);
    }

    @Override
    public List<DeviceEntity> getDeviceListByCpuId(int idCpu) {
        return deviceRepository.findByCpu_IdCpu(idCpu);
    }

    @Override
    public List<ManfStatDTO> getDeviceManufacturerDistribution() {
        return deviceRepository.getDeviceManufacturerDistribution();
    }

    @Override
    public List<DeviceEntity> getDeviceListByType(String typeCode) {
        return deviceRepository.findByDeviceType_DeviceTypeCode(typeCode);
    }

    @Override
    public List<DeviceEntity> getDeviceListByReleaseYear(int releaseYear) {
        return deviceRepository.findByReleaseDevice(releaseYear);
    }

    @Override
    public List<DeviceEntity> getDeviceListByCpuAndManf(int idCpu, String manfDevice) {
        return deviceRepository.findByCpu_IdCpuAndDeviceManf_ManfDevice(idCpu, manfDevice);
    }

    @Override
    public List<BrandCountDTO> getDeviceCountByBrand(String cpuName) {
        return deviceRepository.getDeviceCountByBrand(cpuName);
    }
}
