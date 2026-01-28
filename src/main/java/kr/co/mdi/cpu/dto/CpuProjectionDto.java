package kr.co.mdi.cpu.dto;

import kr.co.mdi.cpu.entity.CpuEntity;

public class CpuProjectionDto {

    private Integer idCpu;
    private String nameCpu;
    private Integer releaseCpu;
    private Integer coreCpu;
    private Integer threadCpu;
    private Float maxghzCpu;
    private Float minghzCpu;

    // 연관관계에서 가져온 값
    private String cpuManfName;   // 제조사 이름
    private String cpuTypeName;   // CPU 타입 이름

    // 생성자
    public CpuProjectionDto(CpuEntity entity) {
        this.idCpu = entity.getIdCpu();
        this.nameCpu = entity.getNameCpu();
        this.releaseCpu = entity.getReleaseCpu();
        this.coreCpu = entity.getCoreCpu();
        this.threadCpu = entity.getThreadCpu();
        this.maxghzCpu = entity.getMaxghzCpu();
        this.minghzCpu = entity.getMinghzCpu();

        // 연관관계 객체에서 필요한 값만 추출
        if (entity.getCpuManf() != null) {
            this.cpuManfName = entity.getCpuManf().getManfCpu();
        }
        if (entity.getCpuType() != null) {
            this.cpuTypeName = entity.getCpuType().getTypeCpu();
        }
    }

    // Getter
    public Integer getIdCpu() { return idCpu; }
    public String getNameCpu() { return nameCpu; }
    public Integer getReleaseCpu() { return releaseCpu; }
    public Integer getCoreCpu() { return coreCpu; }
    public Integer getThreadCpu() { return threadCpu; }
    public Float getMaxghzCpu() { return maxghzCpu; }
    public Float getMinghzCpu() { return minghzCpu; }
    public String getCpuManfName() { return cpuManfName; }
    public String getCpuTypeName() { return cpuTypeName; }
}
