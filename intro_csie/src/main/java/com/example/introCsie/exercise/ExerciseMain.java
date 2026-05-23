package com.example.introCsie.exercise;

public class ExerciseMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Maria Popescu", 100);
        account.deposit(50);
        account.withdraw(30);
        System.out.println(account);

        Library library = new Library();
        Book cleanCode = new Book("Jurnalul unui Burlac", "Mihai Bendeac");
        Member ana = new Member("Ana");

        library.addBook(cleanCode);
        library.addMember(ana);

        library.borrowBook(ana, cleanCode);
        System.out.println(ana);

        library.returnBook(ana, cleanCode);
        System.out.println(cleanCode);
    }
}
