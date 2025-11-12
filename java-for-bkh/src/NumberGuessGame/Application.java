package NumberGuessGame;

import NumberGuessGame.controllor.GameControllor;
import NumberGuessGame.view.InputView;

public class Application {
    public static void main(String[] args) {

        GameControllor controllor = new GameControllor();
        InputView inputView = new InputView(); // 게임 재시작을 위한 입력장치


        boolean playAgain = true; // 게임 재시작을 위한 불린 변수

        while (playAgain) {   // 게임 재시작을 위해서 반복문으로 변경
            controllor.startGame();

            String answer = inputView.getRestartInput(); // 게임 재시작에 대한 답변을 변수로 만듬

            if (answer.equals("N")) {
                playAgain = false;
                System.out.println("프로그램을 종료합니다.");
            }


        }
    }
}