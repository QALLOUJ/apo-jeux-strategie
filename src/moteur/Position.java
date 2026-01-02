package moteur;
import java.io.Serializable;
public abstract class Position implements Serializable{
    private static final long serialVersionUID = 1L;
    public abstract boolean estValide();
    @Override
    public abstract String toString();
}