package data;

import java.util.HashMap;
import logica.Operario;

public class ModeloDatos {

    private HashMap<String, Operario> listaOperarios;

    public ModeloDatos() {
        listaOperarios = new HashMap<>();
    }

    public boolean registrar(Operario op) {

        if (listaOperarios.containsKey(op.getDocumento())) {
            return false;
        }

        listaOperarios.put(op.getDocumento(), op);
        return true;
    }

    public Operario consultar(String documento) {

        if (listaOperarios.containsKey(documento)) {
            return listaOperarios.get(documento);
        }

        return null;
    }

    public void listar() {

        for (Operario op : listaOperarios.values()) {
            System.out.println(op);
        }
    }
}




