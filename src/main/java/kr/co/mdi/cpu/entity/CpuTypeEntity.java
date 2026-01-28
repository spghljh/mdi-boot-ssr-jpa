package kr.co.mdi.cpu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cpu_type")
public class CpuTypeEntity {

    @Id
    @Column(name = "cpu_type_code")
    private String cpuTypeCode;

    @Column(name = "type_cpu", nullable = false)
    private String typeCpu;

    // --- Getter / Setter ---
    public String getCpuTypeCode() {
        return cpuTypeCode;
    }

    public void setCpuTypeCode(String cpuTypeCode) {
        this.cpuTypeCode = cpuTypeCode;
    }

    public String getTypeCpu() {
        return typeCpu;
    }

    public void setTypeCpu(String typeCpu) {
        this.typeCpu = typeCpu;
    }
}
