import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems;

    public Member(String memberId, String name, int maxAllowed) {
        this.memberId = memberId;
        setName(name);
        setMaxAllowed(maxAllowed);
        this.borrowedItems = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Max allowed must be positive");
        }
        this.maxAllowed = maxAllowed;
    }

    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    public void addItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public void removeItem(LibraryItem item) {
        borrowedItems.remove(item);
    }

    public boolean hasItem(LibraryItem item) {
        return borrowedItems.contains(item);
    }
}