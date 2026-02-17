import characters.ProfZvezdochkin;
import characters.Scientist;
import characters.Znayka;
import discussion.Discussion;
import enums.AccuracyLevel;
import enums.Mood;
import exceptions.InvalidDiscussionStateException;
import exceptions.NoQuorumException;
import objects.Book;
import objects.Invitation;
import org.Academy;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();


        AccuracyLevel accuracy = rnd.nextBoolean() ? AccuracyLevel.HIGH : AccuracyLevel.LOW;


        int quorum = 4;


        int membersCount = (rnd.nextInt(100) < 75)
                ? quorum + rnd.nextInt(4)   // 75%: кворум есть
                : rnd.nextInt(quorum);      // 25%кворума нет

        System.out.println("=== СТАРТ СЦЕНАРИЯ ===");
        System.out.println("Научность книги: " + accuracy);
        System.out.println("Кворум требуется: " + quorum + ", пришло: " + membersCount);
        System.out.println();

        Znayka znayka = new Znayka("Знайка", Mood.CALM, 7, 5);
        ProfZvezdochkin prof = new ProfZvezdochkin("Профессор Звёздочкин", Mood.CALM, 9);

        Academy academy = new Academy("Академия астрономических наук", quorum);


        for (int i = 1; i <= membersCount; i++) {
            int taste = rnd.nextInt(101); // 0..100
            academy.addMember(new Scientist("Учёный-" + i, Mood.CALM, taste));
        }


        Book book = znayka.writeBook("Книжка Знайки", accuracy);
        System.out.println("Книга наделала много шума. Коротышки читают её...");
        System.out.println();


        for (var member : academy.getMembers()) {
            if (member instanceof Scientist scientist) {
                scientist.read(book);
                if (scientist.getMood() == Mood.PLEASED) {
                    book.increasePopularity(2);
                }
            }
        }

        System.out.println();
        System.out.println("=== Реакция профессора ===");
        prof.read(book);

        System.out.println();
        System.out.println("=== Предложение обсудить книгу ===");
        prof.proposeDiscussion(academy, book);

        System.out.println();
        System.out.println("=== Приглашение ===");
        Invitation invitation = academy.sendInvitationTo(znayka, book);
        znayka.arrive(invitation);

        System.out.println();
        System.out.println("=== Обсуждение в академии ===");

        try {
            Discussion discussion = academy.holdEvent(book, prof);

            System.out.println();
            System.out.println("=== Защита Знайки ===");
            znayka.defend(book, discussion);

            System.out.println();
            System.out.println("Итог: " + book);
            System.out.println("Итог: " + znayka);

        } catch (NoQuorumException e) {
            System.out.println(e.getMessage());
            System.out.println("Обсуждение перенесли из-за нехватки людей.");
        } catch (InvalidDiscussionStateException e) {
            System.out.println(e.getMessage());
            System.out.println("Сценарий прерван из-за ошибки состояния обсуждения.");
        }

        System.out.println();
        System.out.println("=== КОНЕЦ СЦЕНАРИЯ ===");
    }
}
