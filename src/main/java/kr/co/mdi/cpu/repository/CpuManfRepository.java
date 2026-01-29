package kr.co.mdi.cpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kr.co.mdi.cpu.entity.CpuManfEntity;

public interface CpuManfRepository extends JpaRepository<CpuManfEntity, String> {

    // 제조사 이름으로 조회
    CpuManfEntity findByManfCpu(String manfCpu);
}
