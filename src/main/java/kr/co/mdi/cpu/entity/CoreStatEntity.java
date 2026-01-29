package kr.co.mdi.cpu.entity;

// 통계용 Projection 클래스 (엔티티 아님)
public class CoreStatEntity {

    private int coreCpu;
    private long count;

    protected CoreStatEntity() {}

    public CoreStatEntity(int coreCpu, long count) {
        this.coreCpu = coreCpu;
        this.count = count;
    }

    public int getCoreCpu() { return coreCpu; }
    public long getCount() { return count; }
}
