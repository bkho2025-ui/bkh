package NumberGuessGame.view;

public class OutputView {


    public void printStartMessage() { // 시작 메세지
        System.out.println("=========숫자 맞히기 게임=========");
        System.out.println("1~100 사이의 숫자를 맞혀보세요!");
    }

    public void printResult(int attempts) { // 결과 메세지
        System.out.println("시도 횟수: " + attempts + "회");
//        System.out.println("게임을 종료합니다."); 게임 재시작으로 변경 문구삭제
    }


    public void printHighMessage() {
        System.out.println("틀렸습니다! 더 큰 수입니다! 🔼");

    }

    public void printRowMessage() {
        System.out.println("틀렸습니다! 더 작은 수입니다! 🔽");

    }

    public void printCorrectMessage() {
        System.out.println("정답입니다! 축하합니다! 🎉");
        System.out.println("------------------------------");
    }

    public void printRemainingAttempts(int remaining) {
        System.out.println("남은 기회: "+ remaining +"번" );
        System.out.println("------------------------------");
    }

    public void printGameOverMessage(int answer) {
        System.out.println("💥 기회를 모두 소진했습니다! 정답은 " + answer + "입니다.");
//        System.out.println("다음 기회에 도전하세요!"); 게임 재시작으로 변경 문구삭제
    }
}

