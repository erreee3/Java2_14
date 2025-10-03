public class BusCalc {

    void calculateFare(int age, double distance) {
        int fare = (int)(distance * 100);

        if (age < 6) {
        } else if (age < 12) {
            fare /= 2; // 12歳未満は半額
        } else if (age >= 65) {
            fare -= 150; // 65歳以上は150円引き
            if (fare < 0) { // マイナスにならないように
                fare = 0;
            }
        }

        // 結果を出力
        System.out.println("運賃は " + fare + " 円です。");
    }
}

