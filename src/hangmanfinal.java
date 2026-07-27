import java.util.*;

class WordManager {
    String[] words = {
            "java","computer","hangman","keyboard","internet","program","developer","variable","object","class",
            "inheritance","polymorphism","encapsulation","abstraction","method","function","array","string","integer",
            "boolean","exception","compile","runtime","syntax","debug","code","software","hardware","network",
            "database","server","client","protocol","algorithm","binary","decimal","loop","condition","switch",
            "break","continue","operator","expression","package","import","static","public","private","protected",
            "constructor","interface","thread","process","memory","storage","cloud","data","structure","tree",
            "graph","stack","queue","heap","search","sort","merge","quick","bubble","selection","insertion",
            "recursion","iteration","pointer","reference","objectoriented","system","application","mobile","desktop",
            "android","ios","linux","windows","mac","browser","html","css","javascript","python","ruby","php",
            "mysql","sql","api","json","xml","framework","library","runtimeenv","virtual","machine"
    };

    String getWord() {
        return words[new Random().nextInt(words.length)];
    }
}

class Player {
    int guesses;
    int totalGuesses;
    int warnings = 4;
    char[] guessed = new char[26];
    int count = 0;

    Player(int len) {
        totalGuesses = (int)(len * 1.5);
        guesses = totalGuesses;
    }

    void add(char c) {
        guessed[count++] = c;
    }

    boolean has(char c) {
        for (int i = 0; i < count; i++) {
            if (guessed[i] == c) return true;
        }
        return false;
    }

    void guessDown() {
        guesses--;
    }

    void warnDown() {
        warnings--;
    }
}

class HangmanGame {
    WordManager wm = new WordManager();
    Player p;
    String word;

    HangmanGame() {
        word = wm.getWord();
        p = new Player(word.length());
    }

    void printHangman() {
        double percent = (double) p.guesses / p.totalGuesses;

        System.out.println("\n------ HANGMAN ------");

        if (percent > 0.8) {
            System.out.println("");
        } else if (percent > 0.6) {
            System.out.println("  O");
        } else if (percent > 0.45) {
            System.out.println("  O\n  |");
        } else if (percent > 0.3) {
            System.out.println("  O\n /|");
        } else if (percent > 0.2) {
            System.out.println("  O\n /|\\");
        } else if (percent > 0.1) {
            System.out.println("  O\n /|\\\n /");
        } else {
            System.out.println("  O\n /|\\\n / \\");
            System.out.println("💀 HANGED");
        }

        System.out.println("---------------------\n");
    }

    void showWord() {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (p.has(word.charAt(i))) System.out.print(word.charAt(i) + " ");
            else System.out.print("_ ");
        }
        System.out.println();
    }

    boolean done() {
        for (int i = 0; i < word.length(); i++) {
            if (!p.has(word.charAt(i))) return false;
        }
        return true;
    }

    void play() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Word length: " + word.length());
        System.out.println("Guesses: " + p.guesses);

        while (p.guesses > 0 && !done()) {
            printHangman();

            System.out.println("Guesses left: " + p.guesses);
            System.out.println("Warnings left: " + p.warnings);
            showWord();

            System.out.print("Enter letter: ");
            String in = sc.nextLine().toLowerCase();
            char c = in.charAt(0);

            if (!Character.isLetter(c)) {
                if (p.warnings > 0) p.warnDown();
                else p.guessDown();
                continue;
            }

            if (p.has(c)) {
                if (p.warnings > 0) p.warnDown();
                else p.guessDown();
                continue;
            }

            p.add(c);
            p.guessDown();

            if (word.indexOf(c) >= 0)
                System.out.println("Correct");
            else
                System.out.println("Wrong");

            System.out.println("----------------");
        }

        printHangman();

        if (done()) System.out.println("YOU WIN! Word: " + word);
        else System.out.println("YOU LOSE! Word: " + word);
    }
}=]

public class hangmanfinal {
    public static void main(String[] args) {
        new HangmanGame().play();
    }
}
