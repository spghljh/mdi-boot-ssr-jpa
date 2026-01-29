package kr.co.mdi.device.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import kr.co.mdi.cpu.entity.CpuEntity;

@Entity
@Table(name = "device")
public class DeviceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_device")
    private Integer idDevice;

    @Column(name = "name_device")
    private String nameDevice;

    @Column(name = "lineup_device")
    private String lineupDevice;

    @Column(name = "release_device")
    private Integer releaseDevice;

    @Column(name = "weight_device")
    private Float weightDevice;

    @Column(name = "choice_device")
    private Integer choiceDevice;

    @Column(name = "device_type_code", insertable = false, updatable = false)
    private String deviceTypeCode;

    @Column(name = "device_manf_code", insertable = false, updatable = false)
    private String deviceManfCode;

    @Column(name = "id_cpu", insertable = false, updatable = false)
    private Integer idCpu;

    // --- 관계 매핑 ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cpu", referencedColumnName = "id_cpu")
    private CpuEntity cpu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_type_code", referencedColumnName = "device_type_code")
    private DeviceTypeEntity deviceType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_manf_code", referencedColumnName = "device_manf_code")
    private DeviceManfEntity deviceManf;

    // --- Getter / Setter ---
    public Integer getIdDevice() { return idDevice; }
    public void setIdDevice(Integer idDevice) { this.idDevice = idDevice; }

    public String getNameDevice() { return nameDevice; }
    public void setNameDevice(String nameDevice) { this.nameDevice = nameDevice; }

    public String getLineupDevice() { return lineupDevice; }
    public void setLineupDevice(String lineupDevice) { this.lineupDevice = lineupDevice; }

    public Integer getReleaseDevice() { return releaseDevice; }
    public void setReleaseDevice(Integer releaseDevice) { this.releaseDevice = releaseDevice; }

    public Float getWeightDevice() { return weightDevice; }
    public void setWeightDevice(Float weightDevice) { this.weightDevice = weightDevice; }

    public Integer getChoiceDevice() { return choiceDevice; }
    public void setChoiceDevice(Integer choiceDevice) { this.choiceDevice = choiceDevice; }

    public String getDeviceTypeCode() { return deviceTypeCode; }
    public void setDeviceTypeCode(String deviceTypeCode) { this.deviceTypeCode = deviceTypeCode; }

    public String getDeviceManfCode() { return deviceManfCode; }
    public void setDeviceManfCode(String deviceManfCode) { this.deviceManfCode = deviceManfCode; }

    public Integer getIdCpu() { return idCpu; }
    public void setIdCpu(Integer idCpu) { this.idCpu = idCpu; }

    public CpuEntity getCpu() { return cpu; }
    public void setCpu(CpuEntity cpu) { this.cpu = cpu; }

    public DeviceTypeEntity getDeviceType() { return deviceType; }
    public void setDeviceType(DeviceTypeEntity deviceType) { this.deviceType = deviceType; }

    public DeviceManfEntity getDeviceManf() { return deviceManf; }
    public void setDeviceManf(DeviceManfEntity deviceManf) { this.deviceManf = deviceManf; }
}
