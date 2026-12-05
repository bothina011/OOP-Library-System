import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Library {

    private Map<String, LibraryItem> catalog = new LinkedHashMap<>();
    private Map<String, Member> members = new LinkedHashMap<>();
    private Set<String> borrowedIds = new HashSet<>();

    public void addItem(LibraryItem item) {
        catalog.put(item.getId(), item);
    }

    public void addMember(Member m) {
        members.put(m.getMemberId(), m);
    }

    public void listCatalog() {
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("member " + memberId + " does not exist.");
        }

        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("item " + itemId + " does not exist.");
        }

        if (item.isBorrowed()) {
            throw new LibraryException("item " + itemId + " is already out.");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("member " + memberId + " reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("member " + memberId + " does not exist.");
        }

        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("item " + itemId + " does not exist.");
        }

        if (!member.hasItem(item)) {
            throw new LibraryException("member " + memberId + " did not borrow item " + itemId + ".");
        }

        item.markReturned();
        member.removeItem(item);
        borrowedIds.remove(itemId);
    }



    public void printReport() {
        Map<String, Integer> countByType = new LinkedHashMap<>();
        for (LibraryItem item : catalog.values()) {
            String type = item.getType();
            countByType.put(type, countByType.getOrDefault(type, 0) + 1);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items : " + catalog.size());
        System.out.println("Currently out : " + borrowedIds.size());
        System.out.println("Borrowed ids : " + borrowedIds);
        System.out.println("Items by type : " + countByType);
        System.out.println("Total created : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}