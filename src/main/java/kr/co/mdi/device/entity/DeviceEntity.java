package kr.co.mdi.device.entity;

import jakarta.persistence.*;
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

    // --- 연관관계 매핑 ---
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "device_type_code", referencedColumnName = "device_type_code")
    private DeviceTypeEntity deviceType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "device_manf_code", referencedColumnName = "device_manf_code")
    private DeviceManfEntity deviceManf;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cpu", referencedColumnName = "id_cpu")
    private CpuEntity cpu;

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

    public DeviceTypeEntity getDeviceType() { return deviceType; }
    public void setDeviceType(DeviceTypeEntity deviceType) { this.deviceType = deviceType; }

    public DeviceManfEntity getDeviceManf() { return deviceManf; }
    public void setDeviceManf(DeviceManfEntity deviceManf) { this.deviceManf = deviceManf; }

    public CpuEntity getCpu() { return cpu; }
    public void setCpu(CpuEntity cpu) { this.cpu = cpu; }
}
