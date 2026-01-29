package kr.co.mdi.cpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kr.co.mdi.cpu.entity.CpuTypeEntity;

public interface CpuTypeRepository extends JpaRepository<CpuTypeEntity, String> {

    // CPU 타입 이름으로 조회
    CpuTypeEntity findByTypeCpu(String typeCpu);
}
