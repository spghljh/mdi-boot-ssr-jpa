package kr.co.mdi.device.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "device_manf_brand")
public class DeviceManfEntity {

    @Id
    @Column(name = "device_manf_code")
    private String deviceManfCode;

    @Column(name = "manf_device", nullable = false)
    private String manfDevice;

    // Getter / Setter
    public String getDeviceManfCode() { return deviceManfCode; }
    public void setDeviceManfCode(String deviceManfCode) { this.deviceManfCode = deviceManfCode; }

    public String getManfDevice() { return manfDevice; }
    public void setManfDevice(String manfDevice) { this.manfDevice = manfDevice; }
}
