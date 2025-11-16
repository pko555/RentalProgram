public class Rental {
    private Member member;
    private Item item;
    private int days;
    private boolean active = true;

    public Rental(Member member, Item item, int days) {
        this.member = member;
        this.item = item;
        this.days = days;
    }

    public Member getMember() {
        return member; }


    public Item getItem() {
        return item; }


    public int getDays() {
        return days; }


    public boolean isActive() {
        return active; }



    public void setActive(boolean active) { this.active = active; }
}
