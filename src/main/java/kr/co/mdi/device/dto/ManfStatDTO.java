package kr.co.mdi.device.dto;

public class ManfStatDTO {
    private String manfDevice;
    private long count;

    // JPA Projection
    public ManfStatDTO(String manfDevice, long count) {
        this.manfDevice = manfDevice;
        this.count = count;
    }

    public String getManfDevice() {
        return manfDevice;
    }

    public void setManfDevice(String manfDevice) {
        this.manfDevice = manfDevice;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
