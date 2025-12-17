import java.util.*;

    static final int WIN = 100;
    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;

    static int rollDice(Random r) {
        return r.nextInt(6) + 1;
    }

    static int getOption(Random r) {
        return r.nextInt(3);
    }

    void main() {

        int pos1 = 0, pos2 = 0;
        int diceCount = 0;
        int player = 1;

        Random r = new Random();

        while (pos1 < WIN && pos2 < WIN) {

            int dice = rollDice(r);
            int option = getOption(r);
            diceCount++;

            if (player == 1) {
                int old = pos1;
                if (option == LADDER) pos1 += dice;
                else if (option == SNAKE) pos1 -= dice;

                if (pos1 < 0) pos1 = 0;
                if (pos1 > WIN) pos1 = old;

                System.out.println("Player 1 rolled " + dice + " position = " + pos1);

                if (option != LADDER) player = 2;

            } else {
                int old = pos2;
                if (option == LADDER) pos2 += dice;
                else if (option == SNAKE) pos2 -= dice;

                if (pos2 < 0) pos2 = 0;
                if (pos2 > WIN) pos2 = old;

                System.out.println("Player 2 rolled " + dice + " position = " + pos2);

                if (option != LADDER) player = 1;
            }
        }

        System.out.println("-----------------------");
        if (pos1 == WIN)
            System.out.println("Player 1 wins!");
        else
            System.out.println("Player 2 wins!");

        System.out.println("Total dice rolls = " + diceCount);
}
