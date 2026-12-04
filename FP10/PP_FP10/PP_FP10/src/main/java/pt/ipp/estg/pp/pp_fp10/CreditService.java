
package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author Utilizador
 */
public interface CreditService {

    double getAnnualRate();

    void setAnnualRate(double r);

    double computeMonthlyPayment(double amount, int months);
}
