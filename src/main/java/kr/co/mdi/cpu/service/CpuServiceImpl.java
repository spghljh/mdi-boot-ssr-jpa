package kr.co.mdi.cpu.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.entity.CoreStatEntity;
import kr.co.mdi.cpu.repository.CpuRepository;

@Service
@Transactional(readOnly = true)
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
        return cpuRepository.findByNameCpuContaining(nameCpu).stream().findFirst().orElse(null);
    }

    @Override
    public List<CpuEntity> getCpuListByName(String nameCpu) {
        return cpuRepository.findByNameCpuContaining(nameCpu);
    }

    @Override
    public List<CpuEntity> getHotCpuList() {
        return cpuRepository.findTop10ByChoiceCpuGreaterThanOrderByChoiceCpuDesc(0);
    }

    @Override
    public List<CpuEntity> getCpuListByManufacturerCode(String cpuManfCode) {
        return cpuRepository.findByCpuManf_CpuManfCode(cpuManfCode);
    }

    @Override
    public List<CpuEntity> getCpuListByTypeCode(String cpuTypeCode) {
        return cpuRepository.findByCpuType_CpuTypeCode(cpuTypeCode);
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
    public List<CoreStatEntity> getCoreCpuDistribution() {
        return cpuRepository.getCoreCpuDistribution();
    }
}
