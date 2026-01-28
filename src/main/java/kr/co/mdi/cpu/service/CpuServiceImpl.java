package kr.co.mdi.cpu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import kr.co.mdi.cpu.dto.CoreStatDTO;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.repository.CpuRepository;

@Service
public class CpuServiceImpl implements CpuService {

    private final CpuRepository cpuRepository;

    public CpuServiceImpl(CpuRepository cpuRepository) {
        this.cpuRepository = cpuRepository;
    }

    @Override
    public int getTotalCpuCount() {
        return (int) cpuRepository.count();
    }

    @Override
    public List<CpuEntity> getCpuList() {
        return cpuRepository.findAll();
    }

    @Override
    public CpuEntity getCpuById(Integer cpuId) {
        return cpuRepository.findById(cpuId).orElse(null);
    }

    @Override
    public CpuEntity getCpuByName(String nameCpu) {
        return cpuRepository.findByNameCpu(nameCpu).orElse(null);
    }

    @Override
    public List<CpuEntity> getCpuListByName(String nameCpu) {
        return cpuRepository.findByNameCpuContaining(nameCpu);
    }

    @Override
    public List<CpuEntity> getHotCpuList() {
        return cpuRepository.findByChoiceCpuGreaterThan(5);
    }

    @Override
    public List<CpuEntity> getCpuListByManufacturer(String manfCpu) {
        return cpuRepository.findByCpuManf_ManfCpu(manfCpu);
    }

    @Override
    public List<CpuEntity> getCpuListByCore(int coreCpu) {
        return cpuRepository.findByCoreCpu(coreCpu);
    }

    @Override
    public List<CpuEntity> getCpuListByThread(int threadCpu) {
        return cpuRepository.findByThreadCpu(threadCpu);
    }

    @Override
    public List<CpuEntity> getCpuListByRelease(int releaseCpu) {
        return cpuRepository.findByReleaseCpu(releaseCpu);
    }

    @Override
    public List<CoreStatDTO> getCoreCpuDistribution() {
        return cpuRepository.getCoreCpuDistribution();
    }
}
