package kr.co.mdi.cpu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.dto.CoreStatDTO;

@Repository
public interface CpuRepository extends JpaRepository<CpuEntity, Integer> {

    Optional<CpuEntity> findByNameCpu(String nameCpu);

    List<CpuEntity> findByNameCpuContaining(String nameCpu);

    List<CpuEntity> findByCpuManf_ManfCpu(String manfCpu);

    List<CpuEntity> findByCoreCpu(int coreCpu);

    List<CpuEntity> findByThreadCpu(int threadCpu);

    List<CpuEntity> findByReleaseCpu(int releaseCpu);

    List<CpuEntity> findByChoiceCpuGreaterThan(int choiceCpu);

    // CoreStatDTO는 Projection으로 매핑
    @Query("SELECT new kr.co.mdi.cpu.dto.CoreStatDTO(c.coreCpu, COUNT(c)) " +
           "FROM CpuEntity c GROUP BY c.coreCpu")
    List<CoreStatDTO> getCoreCpuDistribution();
}
