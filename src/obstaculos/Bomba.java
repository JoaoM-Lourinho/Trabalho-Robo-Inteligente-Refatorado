package obstaculos;

import robos.Robo;

public class Bomba extends Obstaculo {
    public Bomba(int x, int y) {
        super("B", x, y);
    }

    @Override
    public void bater(Robo robo) {
        robo.explodirRobo(); 
    }

    @Override
    public boolean deveSerRemovido() {
    return true;
    }
}