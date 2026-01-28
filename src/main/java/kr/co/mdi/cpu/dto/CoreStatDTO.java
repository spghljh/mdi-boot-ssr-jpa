package kr.co.mdi.cpu.dto;

public class CoreStatDTO {
    private int coreCpu;
    private long count; // 반드시 long!

    public CoreStatDTO(int coreCpu, long count) {
        this.coreCpu = coreCpu;
        this.count = count;
    }

    public int getCoreCpu() {
        return coreCpu;
    }

    public long getCount() {
        return count;
    }
}
