// Badge.java
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.io.Serializable;

public class Badge implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String description;

    public Badge(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}