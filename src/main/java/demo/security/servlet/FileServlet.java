package demo.security.servlet;

import demo.security.util.Utils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@WebServlet("/files")
public class FileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String data = request.getParameter("data");

        // Log file fingerprint for audit purposes
        if (data != null) {
            try {
                MessageDigest digest = MessageDigest.getInstance("MD5");
                String fileId = Base64.getEncoder().encodeToString(
                        digest.digest(data.getBytes(StandardCharsets.UTF_8)));
                log("Deleting file with ID: " + fileId);
            } catch (NoSuchAlgorithmException e) {
                log("Unable to generate file fingerprint", e);
            }
        }

        Utils.deleteFile(data);
    }
}
