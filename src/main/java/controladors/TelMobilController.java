package controladors;

import domini.TelMobil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class TelMobilController extends HttpServlet {

    // Llista de telèfons mòbils (simula una base de dades)
    private static List<TelMobil> llistaTelMobils;

    @Override
    public void init() throws ServletException {
        super.init();
        // Inicialitzar la llista amb 3 telèfons "hardcoded"
        if (llistaTelMobils == null) {
            llistaTelMobils = new ArrayList<>();
            llistaTelMobils.add(new TelMobil(1, "Samsung", "Galaxy S21", 2021, false, 699.99));
            llistaTelMobils.add(new TelMobil(2, "Apple", "iPhone 13", 2021, false, 899.00));
            llistaTelMobils.add(new TelMobil(3, "Xiaomi", "Redmi Note 10", 2020, true, 199.50));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            // Determinar l'acció a realitzar
            String accio = request.getParameter("accio");

            if ("eliminar".equals(accio)) {
                // Acció d'eliminar telèfon
                eliminarTelefon(request, out);
            } else {
                // Acció de crear telèfon (comportament per defecte)
                crearTelefon(request, out);
            }
        }
    }

    private void crearTelefon(HttpServletRequest request, PrintWriter out) {
        // Obtenir els paràmetres del formulari
        String idParam = request.getParameter("id");
        String marca = request.getParameter("marca");
        String model = request.getParameter("model");
        String anyParam = request.getParameter("any");
        String reacondicionatParam = request.getParameter("reacondicionat");
        String preuParam = request.getParameter("preu");

        // Verificar que totes les dades arriben amb valor
        if (idParam == null || idParam.trim().isEmpty() ||
            marca == null || marca.trim().isEmpty() ||
            model == null || model.trim().isEmpty() ||
            anyParam == null || anyParam.trim().isEmpty() ||
            preuParam == null || preuParam.trim().isEmpty()) {

            // Mostrar missatge d'error
            mostrarError(out, "Error: tots els camps són obligatoris");
            return;
        }

        try {
            // Convertir els paràmetres a tipus adequats
            Integer id = Integer.parseInt(idParam.trim());
            int any = Integer.parseInt(anyParam.trim());
            double preu = Double.parseDouble(preuParam.trim());
            boolean reacondicionat = "true".equals(reacondicionatParam);

            // Instanciar un nou telèfon
            TelMobil nouTelMobil = new TelMobil(id, marca.trim(), model.trim(), any, reacondicionat, preu);

            // Afegir-lo a la llista de telèfons
            llistaTelMobils.add(nouTelMobil);

            // Mostrar missatge d'èxit
            mostrarExit(out, nouTelMobil);

        } catch (NumberFormatException e) {
            mostrarError(out, "Error: els valors numèrics no són vàlids");
        }
    }

    private void eliminarTelefon(HttpServletRequest request, PrintWriter out) {
        String idEliminarParam = request.getParameter("idEliminar");

        if (idEliminarParam == null || idEliminarParam.trim().isEmpty()) {
            mostrarError(out, "Error: cal especificar un ID per eliminar");
            return;
        }

        try {
            Integer idEliminar = Integer.parseInt(idEliminarParam.trim());

            // Buscar i eliminar el telèfon amb l'ID especificat
            boolean trobat = false;
            for (int i = 0; i < llistaTelMobils.size(); i++) {
                if (llistaTelMobils.get(i).getId().equals(idEliminar)) {
                    llistaTelMobils.remove(i);
                    trobat = true;
                    break;
                }
            }

            if (trobat) {
                mostrarEliminacioExitosa(out, idEliminar);
            } else {
                mostrarError(out, "Error: No s'ha trobat el telèfon mòbil amb ID " + idEliminar);
            }

        } catch (NumberFormatException e) {
            mostrarError(out, "Error: l'ID ha de ser un número vàlid");
        }
    }

    private void mostrarError(PrintWriter out, String missatge) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='ca'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Error</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; background-color: #f4f4f4; }");
        out.println(".error { background-color: #f44336; color: white; padding: 20px; border-radius: 8px; text-align: center; margin-bottom: 20px; }");
        out.println("a { display: inline-block; padding: 10px 20px; background-color: #2196F3; color: white; text-decoration: none; border-radius: 4px; margin: 5px; }");
        out.println("a:hover { background-color: #0b7dda; }");
        out.println(".actions { text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='error'>");
        out.println("<h1>" + missatge + "</h1>");
        out.println("</div>");
        out.println("<div class='actions'>");
        out.println("<a href='index.html'>Tornar al formulari</a>");
        out.println("<a href='TelMobilController'>Veure tots els telèfons</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    private void mostrarEliminacioExitosa(PrintWriter out, Integer id) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='ca'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Eliminació Exitosa</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; background-color: #f4f4f4; }");
        out.println(".success { background-color: #4CAF50; color: white; padding: 20px; border-radius: 8px; text-align: center; margin-bottom: 20px; }");
        out.println(".info { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); margin-bottom: 20px; text-align: center; }");
        out.println("a { display: inline-block; padding: 10px 20px; background-color: #2196F3; color: white; text-decoration: none; border-radius: 4px; margin: 5px; }");
        out.println("a:hover { background-color: #0b7dda; }");
        out.println(".actions { text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='success'>");
        out.println("<h1>El telèfon mòbil amb ID " + id + " s'ha eliminat correctament</h1>");
        out.println("</div>");
        out.println("<div class='info'>");
        out.println("<p><strong>Total de telèfons a la llista:</strong> " + llistaTelMobils.size() + "</p>");
        out.println("</div>");
        out.println("<div class='actions'>");
        out.println("<a href='index.html'>Tornar al formulari</a>");
        out.println("<a href='TelMobilController'>Veure tots els telèfons</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    private void mostrarExit(PrintWriter out, TelMobil telMobil) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='ca'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Èxit</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; background-color: #f4f4f4; }");
        out.println(".success { background-color: #4CAF50; color: white; padding: 20px; border-radius: 8px; text-align: center; margin-bottom: 20px; }");
        out.println(".details { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); margin-bottom: 20px; }");
        out.println("h2 { color: #333; }");
        out.println("p { margin: 10px 0; color: #555; }");
        out.println(".info { background-color: #e7f3ff; padding: 15px; border-left: 4px solid #2196F3; margin-top: 20px; }");
        out.println("a { display: inline-block; padding: 10px 20px; background-color: #2196F3; color: white; text-decoration: none; border-radius: 4px; }");
        out.println("a:hover { background-color: #0b7dda; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='success'>");
        out.println("<h1>Telèfon mòbil creat amb èxit</h1>");
        out.println("</div>");
        out.println("<div class='details'>");
        out.println("<h2>Detalls del telèfon:</h2>");
        out.println("<p><strong>ID:</strong> " + telMobil.getId() + "</p>");
        out.println("<p><strong>Marca:</strong> " + telMobil.getMarca() + "</p>");
        out.println("<p><strong>Model:</strong> " + telMobil.getModel() + "</p>");
        out.println("<p><strong>Any:</strong> " + telMobil.getAny() + "</p>");
        out.println("<p><strong>Reacondicionat:</strong> " + (telMobil.isReacondicionat() ? "Sí" : "No") + "</p>");
        out.println("<p><strong>Preu:</strong> " + String.format("%.2f", telMobil.getPreu()) + " €</p>");
        out.println("<div class='info'>");
        out.println("<p><strong>Total de telèfons a la llista:</strong> " + llistaTelMobils.size() + "</p>");
        out.println("</div>");
        out.println("</div>");
        out.println("<div class='actions' style='text-align: center;'>");
        out.println("<a href='index.html'>Tornar al formulari</a>");
        out.println("<a href='TelMobilController'>Veure tots els telèfons</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            mostrarLlistaTelefons(out);
        }
    }

    private void mostrarLlistaTelefons(PrintWriter out) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='ca'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Llista de Telèfons Mòbils</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; max-width: 900px; margin: 50px auto; padding: 20px; background-color: #f4f4f4; }");
        out.println("h1 { color: #333; text-align: center; margin-bottom: 30px; }");
        out.println(".header-info { background-color: #2196F3; color: white; padding: 15px; border-radius: 8px; text-align: center; margin-bottom: 30px; }");
        out.println("table { width: 100%; background-color: white; border-collapse: collapse; box-shadow: 0 2px 10px rgba(0,0,0,0.1); border-radius: 8px; overflow: hidden; }");
        out.println("th { background-color: #4CAF50; color: white; padding: 15px; text-align: left; font-weight: bold; }");
        out.println("td { padding: 12px 15px; border-bottom: 1px solid #ddd; }");
        out.println("tr:hover { background-color: #f5f5f5; }");
        out.println("tr:last-child td { border-bottom: none; }");
        out.println(".reacondicionat-si { color: #ff9800; font-weight: bold; }");
        out.println(".reacondicionat-no { color: #4CAF50; font-weight: bold; }");
        out.println(".preu { font-weight: bold; color: #2196F3; }");
        out.println(".buida { text-align: center; padding: 50px; background-color: white; border-radius: 8px; color: #999; }");
        out.println(".actions { text-align: center; margin-top: 30px; }");
        out.println("a { display: inline-block; padding: 12px 24px; background-color: #2196F3; color: white; text-decoration: none; border-radius: 4px; margin: 0 10px; }");
        out.println("a:hover { background-color: #0b7dda; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Llista de Telèfons Mòbils</h1>");
        out.println("<div class='header-info'>");
        out.println("<p><strong>Total de telèfons:</strong> " + llistaTelMobils.size() + "</p>");
        out.println("</div>");

        if (llistaTelMobils.isEmpty()) {
            out.println("<div class='buida'>");
            out.println("<h2>No hi ha telèfons a la llista</h2>");
            out.println("</div>");
        } else {
            out.println("<table>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Marca</th>");
            out.println("<th>Model</th>");
            out.println("<th>Any</th>");
            out.println("<th>Reacondicionat</th>");
            out.println("<th>Preu</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            for (TelMobil tel : llistaTelMobils) {
                out.println("<tr>");
                out.println("<td>" + tel.getId() + "</td>");
                out.println("<td>" + tel.getMarca() + "</td>");
                out.println("<td>" + tel.getModel() + "</td>");
                out.println("<td>" + tel.getAny() + "</td>");
                out.println("<td class='" + (tel.isReacondicionat() ? "reacondicionat-si" : "reacondicionat-no") + "'>" +
                           (tel.isReacondicionat() ? "Sí" : "No") + "</td>");
                out.println("<td class='preu'>" + String.format("%.2f", tel.getPreu()) + " €</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
        }

        out.println("<div class='actions'>");
        out.println("<a href='index.html'>Tornar a la pàgina principal</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}

