package Controllers.User;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "UserController", urlPatterns = {"/UserController"})
public class UserController extends HttpServlet {

    private final String loginPage = "Login.jsp";
    private static final String searchController = "SearchController";
    private static final String userDetailsController = "UserDetailsController";
    private static final String createController = "CreateController";
    private static final String deleteController = "DeleteController";
    private static final String updateController = "UpdateController";

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        String url = loginPage;

        try {
            HttpSession session = request.getSession();
            boolean isLoggedIn = session.getAttribute("userLoggedIn") != null;

            if ("Create".equalsIgnoreCase(action)) {
                url = createController;
            } else if (isLoggedIn) {
                if ("Delete".equalsIgnoreCase(action)) {
                    url = deleteController;
                } else if ("Update".equalsIgnoreCase(action)) {
                    url = updateController;
                } else if ("Search".equalsIgnoreCase(action)) {
                    url = searchController;
                } else if ("Details".equalsIgnoreCase(action)) {
                    url = userDetailsController;
                }
            } else {
                url = loginPage;
            }

        } finally {
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}