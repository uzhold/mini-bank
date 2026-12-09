package io.github.uzhold.minibank;

import io.github.uzhold.minibank.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Account[] accounts = new Account[100];
    private static int accountCount = 0;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> openAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> showAll();
                    case "5" -> searchByName();
                    case "6" -> printReport();
                    case "0" -> running = false;
                    default -> System.out.println("Noto'g'ri tanlov");
                }
            } catch (IllegalArgumentException | DateTimeParseException e) {
                System.out.println("Xato: " + e.getMessage());
            }
        }
        System.out.println("Xayr!");
    }

    private static void printReport() {
        BigDecimal total = BigDecimal.ZERO;
        StringBuilder sb = new StringBuilder();
        sb.append("===== BANK HISOBOTI =====").append("\n");
        for(int i =0;i<accountCount;i++){
            sb.append(i + 1).append(". ").append(accounts[i].toString()).append("\n");
            total = total.add(accounts[i].getBalance());
        }
        sb.append("-------------------------").append("\n");

        sb.append("Hisoblar soni: ").append(accountCount).append("\n");
        sb.append("Jami balans: ").append(total);
        System.out.println(sb);
    }

    private static void searchByName() {
        System.out.print("Ism: ");
        String query = sc.nextLine();
        boolean found = false;
        for(int i=0; i<accountCount; i++){
            if(accounts[i].getOwner().getFullName().toLowerCase().contains((query).toLowerCase())){
                System.out.println(accounts[i]);
                found = true;
            }
        }
        if(!found){
            System.out.println("Hech narsa topilmadi");
        }
    }

    private static void printMenu() {
        System.out.println("""

                === MINI-BANK ===
                1. Hisob ochish
                2. Pul qo'yish
                3. Pul yechish
                4. Hamma hisoblar
                5. Mijoz bo'yicha qidirish
                0. Chiqish""");
        System.out.print("Tanlov: ");
    }

    private static void openAccount() {
        if (accountCount == accounts.length) {
            System.out.println("Bank to'lgan, yangi hisob ochib bo'lmaydi");
            return;
        }

        System.out.print("Hisob turi (1 - Jamg'arma, 2 - Kredit): ");
        String type = sc.nextLine().trim();
        if (!type.equals("1") && !type.equals("2")) {
            throw new IllegalArgumentException("Noma'lum hisob turi: " + type);
        }

        System.out.print("F.I.Sh: ");
        String name = sc.nextLine();
        System.out.print("Tug'ilgan sana (YYYY-MM-DD): ");
        LocalDate birthDate = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Pasport (AA1234567): ");
        String passport = sc.nextLine().trim();

        Customer customer = new Customer(name, birthDate, passport);
        String number = String.format("8600-%04d", accountCount + 1);

        Account account = switch (type) {
            case "1" -> new SavingsAccount(number, customer, readAmount("Foiz stavkasi (masalan 0.12): "));
            default  -> new CreditAccount(number, customer, readAmount("Kredit limiti: "));
        };

        accounts[accountCount++] = account;
        System.out.println("✅ Ochildi: " + account);
    }

    private static void deposit() {
        Account account = findAccount();
        account.deposit(readAmount("Summa: "));
        System.out.println("✅ " + account);
    }

    private static void withdraw() {
        Account account = findAccount();
        account.withdraw(readAmount("Summa: "));
        System.out.println("✅ " + account);
    }

    private static void showAll() {
        if (accountCount == 0) {
            System.out.println("Hali hisoblar yo'q");
            return;
        }
        for (int i = 0; i < accountCount; i++) {
            System.out.println(accounts[i]);
        }
    }

    private static Account findAccount() {
        System.out.print("Hisob raqami: ");
        String number = sc.nextLine().trim();
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getNumber().equals(number)) {
                return accounts[i];
            }
        }
        throw new IllegalArgumentException("Hisob topilmadi: " + number);
    }

    private static BigDecimal readAmount(String prompt) {
        System.out.print(prompt);
        return new BigDecimal(sc.nextLine().trim());
    }
}