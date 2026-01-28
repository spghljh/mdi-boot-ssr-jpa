package kr.co.mdi.cpu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cpu")
public class CpuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cpu")
    private Integer idCpu;

    @Column(name = "name_cpu", nullable = true)
    private String nameCpu;

    @Column(name = "release_cpu", nullable = false)
    private Integer releaseCpu;

    @Column(name = "core_cpu")
    private Integer coreCpu;

    @Column(name = "thread_cpu")
    private Integer threadCpu;

    @Column(name = "maxghz_cpu")
    private Float maxghzCpu;

    @Column(name = "minghz_cpu")
    private Float minghzCpu;

    @Column(name = "choice_cpu")
    private Integer choiceCpu;

    // --- 연관관계 매핑 ---
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cpu_type_code", referencedColumnName = "cpu_type_code")
    private CpuTypeEntity cpuType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cpu_manf_code", referencedColumnName = "cpu_manf_code")
    private CpuManfEntity cpuManf;

    // getter/setter
    public Integer getIdCpu() { return idCpu; }
    public void setIdCpu(Integer idCpu) { this.idCpu = idCpu; }

    public String getNameCpu() { return nameCpu; }
    public void setNameCpu(String nameCpu) { this.nameCpu = nameCpu; }

    public Integer getReleaseCpu() { return releaseCpu; }
    public void setReleaseCpu(Integer releaseCpu) { this.releaseCpu = releaseCpu; }

    public Integer getCoreCpu() { return coreCpu; }
    public void setCoreCpu(Integer coreCpu) { this.coreCpu = coreCpu; }

    public Integer getThreadCpu() { return threadCpu; }
    public void setThreadCpu(Integer threadCpu) { this.threadCpu = threadCpu; }

    public Float getMaxghzCpu() { return maxghzCpu; }
    public void setMaxghzCpu(Float maxghzCpu) { this.maxghzCpu = maxghzCpu; }

    public Float getMinghzCpu() { return minghzCpu; }
    public void setMinghzCpu(Float minghzCpu) { this.minghzCpu = minghzCpu; }

    public Integer getChoiceCpu() { return choiceCpu; }
    public void setChoiceCpu(Integer choiceCpu) { this.choiceCpu = choiceCpu; }

    public CpuTypeEntity getCpuType() { return cpuType; }
    public void setCpuType(CpuTypeEntity cpuType) { this.cpuType = cpuType; }

    public CpuManfEntity getCpuManf() { return cpuManf; }
    public void setCpuManf(CpuManfEntity cpuManf) { this.cpuManf = cpuManf; }
}
