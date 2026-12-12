package io.github.uzhold.minibank;

import io.github.uzhold.minibank.exception.AccountNotFoundException;
import io.github.uzhold.minibank.exception.InsufficientFundsException;
import io.github.uzhold.minibank.model.Account;
import io.github.uzhold.minibank.model.Customer;
import io.github.uzhold.minibank.service.Bank;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleMenu {
    private final Bank bank;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleMenu(Bank bank) {
        this.bank = bank;
    }

    public void run() {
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
            }catch (InsufficientFundsException e) {
                System.out.println("❌ Mablag' yetarli emas. Mavjud: " + e.getAvailable()
                        + ", so'ralgan: " + e.getRequested());
            } catch (AccountNotFoundException e) {
                System.out.println("❌ Bunday hisob yo'q: " + e.getNumber());
            }
            catch (IllegalArgumentException | IllegalStateException | DateTimeParseException e) {
                System.out.println("Xato: " + e.getMessage());
            }
        }
        System.out.println("Xayr!");
    }

    private void printMenu() {
        System.out.println("""

                === MINI-BANK ===
                1. Hisob ochish
                2. Pul qo'yish
                3. Pul yechish
                4. Hamma hisoblar
                5. Mijoz bo'yicha qidirish
                6. Bank hisoboti
                0. Chiqish""");
        System.out.print("Tanlov: ");
    }

    private void openAccount() {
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

        Account account = type.equals("1")
                ? bank.openSavings(customer, readAmount("Foiz stavkasi (masalan 0.12): "))
                : bank.openCredit(customer, readAmount("Kredit limiti: "));

        System.out.println("✅ Ochildi: " + account);
    }

    private void deposit() {
        Account account = askAccount();
        account.deposit(readAmount("Summa: "));
        System.out.println("✅ " + account);
    }

    private void withdraw() {
        Account account = askAccount();
        account.withdraw(readAmount("Summa: "));
        System.out.println("✅ " + account);
    }

    private void showAll() {
        Account[] all = bank.getAllAccounts();
        if (all.length == 0) {
            System.out.println("Hali hisoblar yo'q");
            return;
        }
        for (Account account : all) {
            System.out.println(account);
        }
    }

    private void searchByName() {
        System.out.print("Ism: ");
        Account[] found = bank.searchByOwnerName(sc.nextLine().trim());
        if (found.length == 0) {
            System.out.println("Hech narsa topilmadi");
            return;
        }
        for (Account account : found) {
            System.out.println(account);
        }
    }

    private void printReport() {
        Account[] all = bank.getAllAccounts();
        StringBuilder sb = new StringBuilder();
        sb.append("===== BANK HISOBOTI =====\n");
        for (int i = 0; i < all.length; i++) {
            sb.append(i + 1).append(". ").append(all[i]).append("\n");
        }
        sb.append("-------------------------\n");
        sb.append("Hisoblar soni: ").append(all.length).append("\n");
        sb.append("Jami balans: ").append(bank.totalBalance());
        System.out.println(sb);
    }

    private Account askAccount() {
        System.out.print("Hisob raqami: ");
        return bank.findAccount(sc.nextLine().trim());
    }

    private BigDecimal readAmount(String prompt) {
        System.out.print(prompt);
        return new BigDecimal(sc.nextLine().trim());
    }
}