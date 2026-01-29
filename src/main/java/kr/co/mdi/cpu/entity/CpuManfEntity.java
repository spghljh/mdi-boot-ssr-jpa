package kr.co.mdi.cpu.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cpu_manf_brand")
public class CpuManfEntity {

    @Id
    @Column(name = "cpu_manf_code")
    private String cpuManfCode;

    @Column(name = "manf_cpu")
    private String manfCpu;

    // CpuEntity와의 관계 (1:N)
    @OneToMany(mappedBy = "cpuManf", fetch = FetchType.LAZY)
    private List<CpuEntity> cpus;

    // --- Getter / Setter ---
    public String getCpuManfCode() { return cpuManfCode; }
    public void setCpuManfCode(String cpuManfCode) { this.cpuManfCode = cpuManfCode; }

    public String getManfCpu() { return manfCpu; }
    public void setManfCpu(String manfCpu) { this.manfCpu = manfCpu; }

    public List<CpuEntity> getCpus() { return cpus; }
    public void setCpus(List<CpuEntity> cpus) { this.cpus = cpus; }
}
