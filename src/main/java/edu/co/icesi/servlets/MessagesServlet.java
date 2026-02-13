package edu.co.icesi.servlets;

import edu.co.icesi.context.AppContext;
import edu.co.icesi.model.Message;
import edu.co.icesi.repository.MessagesRepository;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;

import java.io.IOException;
import java.io.InputStream;

@WebServlet("/messages")
public class MessagesServlet extends HttpServlet {

    private ApplicationContext applicationContext;
    private MessagesRepository messagesRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        applicationContext = AppContext.getContext();
        messagesRepository = (MessagesRepository) applicationContext.getBean("messageRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        InputStream is = getClass().getClassLoader().getResourceAsStream("index.html");
        String content = new String(is.readAllBytes());

        StringBuilder sb = new StringBuilder();
        messagesRepository.getMessages().forEach(
                item -> sb.append("<li>"+item+"</li>")
        );
        String messagesString = sb.toString();
        
        content = content.replace("$$$MESSAGES$$$", messagesString);
        resp.getWriter().println(content);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("message");
        System.out.println("*****");
        System.out.println(name);
        messagesRepository.addMessage(name);
        System.out.println(messagesRepository.getMessages().size());
        resp.sendRedirect("./messages");
    }
}
