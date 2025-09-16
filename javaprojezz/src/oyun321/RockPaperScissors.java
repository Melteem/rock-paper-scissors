package oyun321;

import java.util.Random;
import java.util.Scanner;

// Oyuncunun seçimlerini temsil eden enum
enum Move {
    TAÞ, KAÐIT, MAKAS
}

// Taþ Kaðýt Makas oyununu uygulayan sýnýf
public class RockPaperScissors {
    // Oyuncunun seçimini kullanýcýdan alma
    private static Move getPlayerMove() {
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        System.out.println("Taþ mý, Kaðýt mý, Makas mý? (Taþ/Kaðýt/Makas): ");
        String input = scanner.nextLine().toUpperCase();
        return Move.valueOf(input);
    }

    // Bilgisayarýn seçimini belirleme
    private static Move getComputerMove() {
        Random random = new Random();
        return Move.values()[random.nextInt(Move.values().length)];
    }

    // Oyun sonucunu kontrol etme
    private static void determineWinner(Move playerMove, Move computerMove) {
        if (playerMove == computerMove) {
            System.out.println("Berabere!");
        } else if ((playerMove == Move.TAÞ && computerMove == Move.MAKAS) ||
                   (playerMove == Move.KAÐIT && computerMove == Move.TAÞ) ||
                   (playerMove == Move.MAKAS && computerMove == Move.KAÐIT)) {
            System.out.println("Tebrikler, kazandýnýz!");
        } else {
            System.out.println("Üzgünüz, bilgisayar kazandý.");
        }
    }

    public static void main(String[] args) {
        int round = 3; // Toplam el sayýsý
        
        for (int i = 0; i < round; i++) {
            System.out.println("El " + (i + 1) + " / " + round);
            
            Move playerMove = getPlayerMove();
            Move computerMove = getComputerMove();
            
            System.out.println("Bilgisayarýn seçimi: " + computerMove);
            determineWinner(playerMove, computerMove);
            System.out.println();
        }
    }
}
