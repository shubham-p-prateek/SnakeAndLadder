package com.game;

import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadder {

    public static void main(String[] args) {
        PlaySnakeAndLadder playSnakeAndLadder = new PlaySnakeAndLadder();
        playSnakeAndLadder.playGame();
    }


}

class PlaySnakeAndLadder {
    private static final Random random = new Random();
    public void playGame() {

        // Ask Name of Both Player Details
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Player 1 Name");
        Player player1 = new Player(sc.nextLine());
        System.out.println("Enter Player 2 Name");
        Player player2 = new Player(sc.nextLine());

        boolean player1Turn = true;
        boolean gameWon = false;
        Player currentPlayer = player1;


        while (!gameWon) {
            // Ask to Roll Dice
            System.out.println((player1Turn ? player1.getName() : player2.getName()) + " Please Enter R to roll the Dice");
            String s = sc.next();
            if (!s.equals("R")) {
                System.out.println("Invalid input. Press R to roll.");
                continue;
            }
            //ROLL DICE
            int diceValue = rollDice();
            System.out.println("Dice Value: " + diceValue);

            //Next Move
            nextPosition(currentPlayer, diceValue);
            //Check WIN
            gameWon = checkWin(currentPlayer);
            if (gameWon) {
                System.out.println("Game Won by " +currentPlayer.getName());
                break;
            }
            System.out.println("Current Position " + (currentPlayer.getCurrPosition()));
            player1Turn = !player1Turn;
            currentPlayer = player1Turn ? player1 : player2;
        }

        sc.close();
    }
    public void nextPosition(Player currentPlayer, int diceValue) {
        int position = currentPlayer.getCurrPosition() + diceValue;
        //Check position exceeds
        if (position > 100) {
            System.out.println("Position exceeds 100. Stay at same position.");
            return;
        }
        // Check to next positon snake or ladder
        position = SnakeAndLadderCoordinates.getFinalPosition(position);
        currentPlayer.setCurrPosition(position);
    }

    static class SnakeAndLadderCoordinates {

        static final Map<Integer, Integer> snake = Map.of(
                99, 54,
                70, 55,
                52, 42,
                25, 2,
                95, 72
        );

        static final Map<Integer, Integer> ladder = Map.of(
                6, 25,
                11, 40,
                60, 85,
                46, 90,
                17, 69
        );

        public static int getFinalPosition(int position) {
            if (snake.containsKey(position)) {
                System.out.println("Snake bites !!!!!!!");
                return snake.get(position);
            }
            if (ladder.containsKey(position)) {
                System.out.println("Climbed ladder !!!!!!!!");
                return ladder.get(position);
            }
            return position;
        }
    }


    private int rollDice() {
        return random.nextInt(6) + 1;
    }

    private boolean checkWin(Player currentPlayer) {
        return currentPlayer.getCurrPosition() == 100;
    }
}


class Player {
    private final String name;
    private int currPosition;

    Player(String name) {
        this.name = name;
    }

    public int getCurrPosition() {
        return currPosition;
    }

    public void setCurrPosition(int currPosition) {
        this.currPosition = currPosition;
    }

    public String getName() {
        return name;
    }

}




