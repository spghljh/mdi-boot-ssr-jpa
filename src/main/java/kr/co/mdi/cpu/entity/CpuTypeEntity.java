package kr.co.mdi.cpu.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cpu_type")
public class CpuTypeEntity {

    @Id
    @Column(name = "cpu_type_code")
    private String cpuTypeCode;

    @Column(name = "type_cpu")
    private String typeCpu;

    // CpuEntity와의 관계 (1:N)
    @OneToMany(mappedBy = "cpuType", fetch = FetchType.LAZY)
    private List<CpuEntity> cpus;

    // --- Getter / Setter ---
    public String getCpuTypeCode() { return cpuTypeCode; }
    public void setCpuTypeCode(String cpuTypeCode) { this.cpuTypeCode = cpuTypeCode; }

    public String getTypeCpu() { return typeCpu; }
    public void setTypeCpu(String typeCpu) { this.typeCpu = typeCpu; }

    public List<CpuEntity> getCpus() { return cpus; }
    public void setCpus(List<CpuEntity> cpus) { this.cpus = cpus; }
}
