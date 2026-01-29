package kr.co.mdi.device.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.entity.ManfStatEntity;
import kr.co.mdi.device.repository.DeviceRepository;
import kr.co.mdi.device.repository.ManfStatRepository;

@Service
@Transactional(readOnly = true)
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;
    private final ManfStatRepository manfStatRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository,
                             ManfStatRepository manfStatRepository) {
        this.deviceRepository = deviceRepository;
        this.manfStatRepository = manfStatRepository;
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
        // 관계 매핑 덕분에 JPA 네이밍 규칙 사용 가능
        return deviceRepository.findByCpu_NameCpu(cpuName);
    }

    @Override
    public List<DeviceEntity> getDeviceListByName(String nameDevice) {
        return deviceRepository.findByNameDeviceContaining(nameDevice);
    }

    @Override
    public List<DeviceEntity> getHotDeviceList() {
        return deviceRepository.findTop10ByChoiceDeviceGreaterThanOrderByChoiceDeviceDesc(0);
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
    public List<ManfStatEntity> getDeviceManufacturerDistribution() {
        return manfStatRepository.getDeviceManufacturerDistribution();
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
}
