import scrapbooks.model.Scrapbook;
import scrapbooks.DBConnection;

protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession(false);

    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int userId = (int) session.getAttribute("userId");

    List<Scrapbook> scrapbooks = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM scrapbook WHERE user_id = ? ORDER BY created_date DESC"
        );

        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            scrapbooks.add(new Scrapbook(
                    rs.getInt("scrapbook_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDate("created_date")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    request.setAttribute("scrapbooks", scrapbooks);
    RequestDispatcher rd = request.getRequestDispatcher("gallery.jsp");
    rd.forward(request, response);
}
