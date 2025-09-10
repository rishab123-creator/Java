public class Room {
    int roomno;
    String roomtype;
    String roomarea;
    boolean Acmachine;

    public void setData(int roomno, String roomtype, String roomarea, boolean Acmachine) {
        this.roomno = roomno;
        this.roomtype = roomtype;
        this.roomarea = roomarea;
        this.Acmachine = Acmachine;
    }

    public void showData() {
        System.out.println("Room number is: " + roomno);
        System.out.println("Room type is: " + roomtype);
        System.out.println("Room area is: " + roomarea);
        System.out.println("AC availability is: " + Acmachine);
    }

    public static void main(String[] args) {
        Room r = new Room();
        r.setData(1, "single", "poolside", true);
        r.showData();
    }
}
