public class Amphibienfahrzeug implements ILandfahrzeug, IWasserfahrzeug{
    private Landfahrzeug landfahrzeug = new Landfahrzeug();
    private Wasserfahrzeug wasserfahrzeug = new Wasserfahrzeug();
    
    public void starten() {
        landfahrzeug.starten();
        wasserfahrzeug.starten();
    }

    public void stoppen() {
        landfahrzeug.stoppen();
        wasserfahrzeug.stoppen();
    }

    public void fahren() {
        landfahrzeug.fahren();
    }

    public void schwimmen() {
        wasserfahrzeug.schwimmen();
    }
}