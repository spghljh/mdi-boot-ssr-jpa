package kr.co.mdi.device.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "device_type")
public class DeviceTypeEntity {

    @Id
    @Column(name = "device_type_code")
    private String deviceTypeCode;

    @Column(name = "type_device", nullable = false)
    private String typeDevice;

    // Getter / Setter
    public String getDeviceTypeCode() { return deviceTypeCode; }
    public void setDeviceTypeCode(String deviceTypeCode) { this.deviceTypeCode = deviceTypeCode; }

    public String getTypeDevice() { return typeDevice; }
    public void setTypeDevice(String typeDevice) { this.typeDevice = typeDevice; }
}
