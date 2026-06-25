package alpha.code;

import java.io.Serializable;

//represents a trader.
public class User implements Serializable {
    private String name;
    public Portfolio portfolio = new Portfolio();

    public User(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }


}
