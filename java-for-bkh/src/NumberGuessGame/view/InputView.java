package NumberGuessGame.view;


import java.util.Scanner;

    public class InputView {

        private final Scanner sc = new Scanner(System.in);

    public int getUserinput() {  // 입력받은 숫자를 int 타입으로 반환!
        while (true) {
            System.out.print("숫자를 입력하세요: ");
            String input = sc.nextLine();

            // 입력값이 숫자인지 검사 (정규식 사용)
            if (input.matches("\\d+")) { // 숫자만 포함되어 있다면
                return Integer.parseInt(input);
            } else {
                System.out.println("⚠ 숫자만 입력해주세요!");
            }
        }
    }

        public String getRestartInput() {
            System.out.print("게임을 다시 하시겠습니까? (Y/N): ");
            return sc.next().toUpperCase(); // 대소문자 구분 없이 처리
        }

    }


