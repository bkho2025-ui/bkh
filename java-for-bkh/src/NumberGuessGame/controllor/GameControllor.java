package NumberGuessGame.controllor;

import NumberGuessGame.model.Game;
import NumberGuessGame.view.InputView;
import NumberGuessGame.view.OutputView;

public class GameControllor {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final Game game = new Game();
    private final int MAX_ATTEMPTS = 5;

    public void startGame() {
        outputView.printStartMessage();

        game.generateAnswer();

        boolean isCorrect = false;

        while (!isCorrect && game.getAttempts() < MAX_ATTEMPTS) {  // 정답이거나 최대횟수를 초과했을때
            int remaining = MAX_ATTEMPTS - game.getAttempts(); // 남은 기회
            outputView.printRemainingAttempts(remaining); // 남은 기회 안내


            int userGuess = inputView.getUserinput();
            isCorrect = checkAnswer(userGuess);
            game.increaseAttempts(); // 시도횟수 늘리기
        }

        if (!isCorrect) {
            outputView.printGameOverMessage(game.getAnswer());
        }


        outputView.printResult(game.getAttempts());
    }



    private boolean checkAnswer(int guess) {
        int answer = game.getAnswer();

        if(guess < answer) {
            outputView.printHighMessage();
            return false; //오답
    } else if (guess > answer) {
            outputView.printRowMessage();
            return false; // 오답
        } else {
            outputView.printCorrectMessage();
            return true;  // 정답
        }
        }

}
