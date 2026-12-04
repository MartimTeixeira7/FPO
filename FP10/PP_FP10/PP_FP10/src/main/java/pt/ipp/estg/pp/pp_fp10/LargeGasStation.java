
package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author Utilizador
 */
public class LargeGasStation extends GasStation implements CoffeeService {

    private double coffeePrice;

    public LargeGasStation(String name, int vatNumber, double gasPrice, double coffeePrice) {
        super(name, vatNumber, gasPrice);
        this.coffeePrice = coffeePrice >= 0 ? coffeePrice : 0.5;
    }

    @Override
    public double getCoffeePrice() {
        return coffeePrice;
    }

    @Override
    public void setCoffeePrice(double p) {
        if (p >= 0) {
            this.coffeePrice = p;
        }
    }

    @Override
    public double getCoffeeTotal(int coffees) {
        return coffees * coffeePrice;
    }
}
