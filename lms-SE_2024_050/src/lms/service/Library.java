
package lms.service;

import lms.model.*;
import lms.exception.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {

    private final List<LibraryItem> items = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public List<Member> getMembers() {
        return members;
    }


    public Member findMember(String memberId) {

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        throw new MemberNotFoundException(memberId);
    }

    public LibraryItem findItem(String itemId)
            throws ItemNotAvailableException {

        for (LibraryItem item : items) {
            if (item.getId().equals(itemId)) {
                return item;
            }
        }

        throw new ItemNotAvailableException(
                "No item with id '" + itemId + "'"
        );
    }


    public void borrowItem(String itemId, String memberId)
            throws ItemNotAvailableException {

        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        lend(item, member);
    }


    public void returnItem(String itemId)
            throws ItemNotAvailableException {

        LibraryItem item = findItem(itemId);
        item.returnItem();
    }


    public void lend(Loanable thing, Member member)
            throws ItemNotAvailableException {

        thing.loan(member);
    }


    public void reserveIfPossible(
            LibraryItem item, Member member) {

        if (item instanceof Reservable r) {
            r.reserve(member);
        } else {
            System.out.println(
                    item.getTitle() + " cannot be reserved."
            );
        }
    }


    public void printMembersByActivity() {

        List<Member> sortedMembers = new ArrayList<>(members);

        Collections.sort(sortedMembers);

        System.out.println("--- Members ranked by activity ---");

        for (Member member : sortedMembers) {
            System.out.println(
                    member.getName() + " (" +
                            member.getBorrowedCount() + " borrowed)"
            );
        }
    }
}
