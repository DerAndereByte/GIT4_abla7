package hsd.inflab.swe;

public class Person {
    private String name;
    private String geburtsjahr;
    private boolean verheiratet;
    
    public Person(String name, String geburtsjahr, boolean verheiratet) {
        this.name = name;
        this.geburtsjahr = geburtsjahr;
        this.verheiratet = verheiratet;
    }

    public String getName() {
        return name;
    }

    public String getGeburtsjahr() {
        return geburtsjahr;
    }

    public boolean getVerheiratet() {
        return verheiratet;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGeburtsjahr(String geburtsjahr) {
        this.geburtsjahr = geburtsjahr;
    }

    public void setVerheiratet(boolean verheiratet) {
        this.verheiratet = verheiratet;
    }

}
