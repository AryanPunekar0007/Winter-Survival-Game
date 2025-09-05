package game;

public class HydrationState implements Hydration {
    private int hydration = 20;

    @Override
    public void modifyHydration(int amount) {
        hydration += amount;

        if (hydration > 20) {
            hydration = 20;
        } else if (hydration < 0) {
            hydration = 0;
        }
    }


    @Override
    public int getHydration() {
        return hydration;
    }

}
