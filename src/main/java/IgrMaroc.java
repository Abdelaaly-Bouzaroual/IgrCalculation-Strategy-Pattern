public class IgrMaroc implements Igr {


    @Override
    public double calculerIGR(double salaireBrutMensuel) {
        double salaire =0;
        if (salaireBrutMensuel > 4000.00 && salaireBrutMensuel < 120000) {
            salaire = 0.2 * salaireBrutMensuel;
        }else if (salaireBrutMensuel < 4000.00) {
            salaire = 0.05 * salaireBrutMensuel;
        }
        else if (salaireBrutMensuel > 120000) {
            salaire = 0.42 * salaireBrutMensuel;
        }
        return salaire;
    }
}
