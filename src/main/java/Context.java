public class Context {
    public Igr igrStratery;

    public void setIgrStratery(Igr igrStratery) {
        this.igrStratery = igrStratery;
    }

    public double executeIgrStratery(double salary) {
        return igrStratery.calculerIGR(salary);
    }
}
