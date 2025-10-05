import javax.swing.JFrame;

public class FrameSanple {
	public static void main(String[] args) {
		JFrame app = new JFrame(); // 窓（フレーム）を表示するクラスJFrameのインスタンスを生成する
		app.setSize(400, 300); // 窓の大きさを設定する
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 窓を閉じた（Xボタンを押した）時の動作（プログラムを終了する）を設定する．
		app.setVisible(true); // 窓を可視化する
	}
}
