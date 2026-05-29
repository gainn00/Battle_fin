package Players;

import view.CharacterView;

public class BattleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Harry 해리 = new Harry("해리", 100, 90, new Expelliarmus("Expelliarmus", 50, 40), "Harry.png");// 이름, 체력, 마나,
																									// 주문(주문이름, 데미지,
																									// 마나소모)
		Hermione 헤르미온느 = new Hermione("헤르미온느", 90, 120, new Stupefy("Stupefy", 40, 30), "Hermione.png");
		Ron 론 = new Ron("론", 110, 80, new Protego("Protego", 25, 20), "Ron.png");
		Draco 드레이코 = new Draco("드레이코", 95, 100, new ExpectoPatronum("ExpectoPatronum", 15, 10), "Draco.png");

		CharacterView view = new CharacterView();
		view.setVisible(true);

	}

}
