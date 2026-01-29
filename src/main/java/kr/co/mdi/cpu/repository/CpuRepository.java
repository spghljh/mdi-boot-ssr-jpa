package kr.co.mdi.cpu.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.entity.CoreStatEntity;

public interface CpuRepository extends JpaRepository<CpuEntity, Integer> {

    List<CpuEntity> findByNameCpuContaining(String nameCpu);

    // 연관 엔티티 CpuManfEntity의 필드 cpuManfCode 기준 검색
    List<CpuEntity> findByCpuManf_CpuManfCode(String cpuManfCode);

    // 연관 엔티티 CpuTypeEntity의 필드 cpuTypeCode 기준 검색
    List<CpuEntity> findByCpuType_CpuTypeCode(String cpuTypeCode);

    List<CpuEntity> findByCoreCpu(int coreCpu);
    List<CpuEntity> findByThreadCpu(int threadCpu);
    List<CpuEntity> findByReleaseCpu(int releaseCpu);

    List<CpuEntity> findTop10ByChoiceCpuGreaterThanOrderByChoiceCpuDesc(int minChoiceCpu);

    // Projection DTO 반환
    @Query("SELECT new kr.co.mdi.cpu.entity.CoreStatEntity(c.coreCpu, COUNT(c)) " +
           "FROM CpuEntity c GROUP BY c.coreCpu ORDER BY c.coreCpu")
    List<CoreStatEntity> getCoreCpuDistribution();
}
