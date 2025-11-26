package com.hiikkolab.shop;

import com.hiikkolab.shop.persistence.entity.Product;
import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.util.Random;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

  private String message;
  private final Random random = new Random();
  private final String[] names = new String[]{"Яблуко", "Апельсин", "Кокос", "Банан",
      "Виноград", "Вишня", "Чорниця", "Малина", "Ківі", "Груша"};

  @Override
  public void init() {
    message = "Магазин фруктів!";
    System.out.println("HelloServlet initialized");
  }

  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    Product[] products = new Product[10];
    StringBuilder productHtml = new StringBuilder();
    for (int i = 0; i < products.length; i++) {
      Product product = new Product
          (i, names[random.nextInt(10)], random.nextInt(1000));
      products[i] = product;
      productHtml.append("<li>")
          .append(product.id())
          .append(" ")
          .append(product.name())
          .append(" ")
          .append(product.price())
          .append(" ")
          .append("</li>")
          .append("\n");
    }


    response.setContentType("text/html");

    // Hello
    PrintWriter out = response.getWriter();
    out.println("<html><body>");
    out.println("<h1>" + message + "</h1>");
    out.println("<ul>" + productHtml + "</ul>");
    out.println("</body></html>");
  }

  @Override
  public void destroy() {

  }
}