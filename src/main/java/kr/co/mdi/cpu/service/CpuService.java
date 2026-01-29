package kr.co.mdi.cpu.service;

import java.util.List;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.entity.CoreStatEntity;

public interface CpuService {
    int getTotalCpuCount();

    List<CpuEntity> getCpuList();

    CpuEntity getCpuById(Integer cpuId);

    CpuEntity getCpuByName(String nameCpu);

    List<CpuEntity> getCpuListByName(String nameCpu);

    List<CpuEntity> getHotCpuList();

    // 제조사 코드로 CPU 목록 조회
    List<CpuEntity> getCpuListByManufacturerCode(String cpuManfCode);

    // CPU 타입 코드로 CPU 목록 조회
    List<CpuEntity> getCpuListByTypeCode(String cpuTypeCode);

    List<CpuEntity> getCpuListByCore(int coreCpu);

    List<CpuEntity> getCpuListByThread(int threadCpu);

    List<CpuEntity> getCpuListByRelease(int releaseCpu);

    List<CoreStatEntity> getCoreCpuDistribution();
}
