package cl.ipss.demo_api.models;

import java.util.List;
import lombok.Data;

@Data
public class Fabricante {

    private String name;
    private List<Consola> Consola;
}
