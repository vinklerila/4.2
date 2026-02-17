package org;

import characters.Character;
import exceptions.NoQuorumException;
import interfaces.Speaker;
import objects.Book;

import java.util.ArrayList;
import java.util.Objects;

public abstract class Organization {
    protected final String name;
    protected final ArrayList<Character> members;
    protected final int quorum;

    protected Organization(String name, int quorum) {
        this.name = name;
        this.quorum = quorum;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getQuorum() {
        return quorum;
    }

    public ArrayList<Character> getMembers() {
        return members;
    }

    public void addMember(Character character) {
        members.add(character);
    }

    public void checkQuorum() throws NoQuorumException {
        if (members.size() < quorum) {
            throw new NoQuorumException(quorum, members.size());
        }
    }

    public abstract discussion.Discussion holdEvent(Book book, Speaker speaker) throws NoQuorumException;

    @Override
    public String toString() {
        return "Organization{name='" + name + "', members=" + members.size() + ", quorum=" + quorum + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Organization that)) return false;
        return quorum == that.quorum && Objects.equals(name, that.name) && Objects.equals(members, that.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, members, quorum);
    }
}
