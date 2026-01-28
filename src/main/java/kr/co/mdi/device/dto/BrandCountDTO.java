package kr.co.mdi.device.dto;

/**
 * Projection DTO
 */
public class BrandCountDTO {
    private String brand;
    private long count;

    public BrandCountDTO(String brand, long count) {
        this.brand = brand;
        this.count = count;
    }

    public String getBrand() {
        return brand;
    }

    public long getCount() {
        return count;
    }
}
