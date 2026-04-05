package principal;

import dao.UsuarioDAO;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        // INSERTAR
        Usuario u = new Usuario(0, "Javier", "Perez", "1234");
        dao.insertar(u);

        // LISTAR
        System.out.println("Lista de usuarios:");
        for (Usuario user : dao.listar()) {
            System.out.println(user.getId() + " - " + user.getNombre());
        }

        // ACTUALIZAR
        u.setId(1);
        u.setNombre("Carlos");
        dao.actualizar(u);

        // ELIMINAR
        dao.eliminar(1);
    }
}