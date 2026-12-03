package demo.security.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/helloWorld")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public HomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
        String name = request.getParameter("name");
        if (name == null) {
            sendErrorSafely(response, HttpServletResponse.SC_BAD_REQUEST, "Missing name");
            return;
        }
        response.setContentType("text/html");
        try (PrintWriter out = response.getWriter()) {
            out.print("<h2>Hello "+name.trim()+ "</h2>");
        } catch (IOException e) {
            log("Failed to write greeting response", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) {
        doGet(request, response);
    }

    private void sendErrorSafely(HttpServletResponse response, int status, String message) {
        try {
            response.sendError(status, message);
        } catch (IOException e) {
            log("Failed to send error response", e);
        }
    }

}
