package NumberGuessGame.model;

import java.util.Random;

public class Game {

    private static int answer;  // 게임의 정답
    private static int attempts; // 사용자가 시도한 횟수


    public static void generateAnswer() {
        Random random = new Random();
        answer = random.nextInt(100)+1;
        attempts = 0;
    }

    public void increaseAttempts() {
        attempts++;// 횟수늘리기
    }

    public int getAnswer() {
        return answer;
    }

    public int getAttempts() {
        return attempts;
    }

}
