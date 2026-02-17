package org;

import characters.Character;
import characters.Scientist;
import characters.Znayka;
import discussion.Discussion;
import exceptions.NoQuorumException;
import interfaces.Speaker;
import objects.Book;
import objects.Invitation;

import java.util.Objects;

public class Academy extends Organization {

    public Academy(String name, int quorum) {
        super(name, quorum);
    }

    public void agreeToDiscuss(Book book) {
        System.out.println(name + " дала согласие обсудить книгу \"" + book.getTitle() + "\".");
    }

    public Invitation sendInvitationTo(Znayka znayka, Book book) {
        Invitation invitation = new Invitation(name, znayka.getName(),
                "Обсуждение книги: " + book.getTitle());
        System.out.println(name + " направила приглашение Знайке.");
        return invitation;
    }

    @Override
    public Discussion holdEvent(Book book, Speaker speaker) throws NoQuorumException {
        checkQuorum();

        System.out.println("Собрался кворум. Присутствует: " + members.size() + ", требуется: " + quorum);
        Discussion discussion = new Discussion();

        discussion.start();


        speaker.makeReport(discussion, book);


        for (Character c : members) {
            if (c instanceof Scientist scientist) {
                String before = scientist.getMood().name();
                scientist.reactTo(book);
                String after = scientist.getMood().name();


                if (after.equals("PLEASED")) {
                    book.increasePopularity(1);
                    discussion.addNote("похвала: учёным понравилось (мood " + before + " -> " + after + ")");
                } else {
                    discussion.addNote("критика: есть недовольство (мood " + before + " -> " + after + ")");
                }
            }
        }

        discussion.finish();
        return discussion;
    }

    @Override
    public String toString() {
        return "Academy{name='" + name + "', members=" + members.size() + ", quorum=" + quorum + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        return o instanceof Academy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), "Academy");
    }
}
