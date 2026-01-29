package kr.co.mdi.device.entity;

// 통계용 Projection DTO
public class ManfStatEntity {

    private String manfDevice;
    private long count;

    // 기본 생성자
    protected ManfStatEntity() {}

    // JPQL new 구문에서 사용할 생성자
    public ManfStatEntity(String manfDevice, long count) {
        this.manfDevice = manfDevice;
        this.count = count;
    }

    // Getter
    public String getManfDevice() { return manfDevice; }
    public long getCount() { return count; }
}
