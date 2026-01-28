package kr.co.mdi.cpu.service;

import java.util.List;

import kr.co.mdi.cpu.dto.CoreStatDTO;
import kr.co.mdi.cpu.entity.CpuEntity;

public interface CpuService {
    
    int getTotalCpuCount();

    List<CpuEntity> getCpuList();

    CpuEntity getCpuById(Integer cpuId);
    
    CpuEntity getCpuByName(String nameCpu);

    List<CpuEntity> getCpuListByName(String nameCpu);
    
    List<CpuEntity> getHotCpuList();
    
    List<CpuEntity> getCpuListByManufacturer(String manfCpu);

    List<CpuEntity> getCpuListByCore(int coreCpu);
    
    List<CpuEntity> getCpuListByThread(int threadCpu);
    
    List<CpuEntity> getCpuListByRelease(int releaseCpu);

    List<CoreStatDTO> getCoreCpuDistribution();
}
