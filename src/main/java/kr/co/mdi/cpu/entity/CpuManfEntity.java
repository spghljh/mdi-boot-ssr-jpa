package kr.co.mdi.cpu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cpu_manf_brand")
public class CpuManfEntity {

    @Id
    @Column(name = "cpu_manf_code")
    private String cpuManfCode;

    @Column(name = "manf_cpu", nullable = false)
    private String manfCpu;

    // --- Getter / Setter ---
    public String getCpuManfCode() {
        return cpuManfCode;
    }

    public void setCpuManfCode(String cpuManfCode) {
        this.cpuManfCode = cpuManfCode;
    }

    public String getManfCpu() {
        return manfCpu;
    }

    public void setManfCpu(String manfCpu) {
        this.manfCpu = manfCpu;
    }
}
