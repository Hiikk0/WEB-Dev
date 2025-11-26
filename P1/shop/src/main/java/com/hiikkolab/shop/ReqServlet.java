package com.hiikkolab.shop;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;

@WebServlet ("/req-servlet")
public class ReqServlet extends HttpServlet {

  @Override
  public void init(){

  }

  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    HttpSession session = request.getSession(true);
    Integer counter = (Integer) session.getAttribute("counter");
    if (counter == null){
      counter = 0;
    }
    counter++;
    session.setAttribute("counter", counter);
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    out.println("<html><body>");
    out.println("<h2>Інформація про HTTP-запит</h2>");
    out.println("\n");
    out.println("<ul>");
    out.println("<li> Метод запиту: " + request.getMethod() + "</li>");
    out.println("<li> URI: " + request.getRequestURI() + "</li>");
    out.println("<li> Рядок параметрів: " + (request.getQueryString() != null
        ? request.getQueryString() : "Немає") + "</li>");
    out.println("<li> Протокол: " + request.getProtocol() + "</li>");
    out.println("<li> Контексний шлях: " + request.getContextPath() + "</li>");
    out.println("<li> Хост клієнта: " + request.getRemoteHost() + "</li>");
    out.println("<li> IP клієнта: " + request.getRemoteAddr() + "</li>");

    out.println("<li> Заголовки запиту: </li>");
    ArrayList<String> headerList = Collections.list(request.getHeaderNames());
    for (String header : headerList) {
      out.println("<li> \t" + header + ": " + request.getHeader(header) + "</li>");
    }

    out.println("<li> Параметри запиту: </li>");
    ArrayList<String> paramList = Collections.list(request.getParameterNames());
    if (paramList.isEmpty()) {
      out.println("Немає параметрів");
    }
    else {
      for (String param : paramList) {
        out.println("\t<li>" + param + ": " + request.getParameter(param) + "</li>");
      }
    }

    out.println("<li> Печиво: </li>");
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
      for (Cookie cookie : cookies) {
        out.println("\t<li>" + cookie.getName() + ": " + cookie.getValue() + "</li>");
      }
    }
    else out.println("\t<li> Нема печива :( </li>");

    out.println("<li> Дані сесії: </li>");
    out.println("\t<li> Ідентифікатор сесії: " + request.getSession().getId() + "</li>");
    out.println("\t<li> Час створення сесії: " + Instant.ofEpochMilli(request.getSession().getCreationTime()) + "</li>");
    out.println("\t<li> Максимальний час неактивності до видалення: " + request.getSession().getMaxInactiveInterval()/60 + " хвилин </li>");
    out.println("\t<li> Останній час доступу: " + Instant.ofEpochMilli(request.getSession().getLastAccessedTime()) + "</li>");
    out.println("\t<li> Кількість входів на сторінку з цього браузеру: " + request.getSession().getAttribute("counter") + "</li>");
    out.println("</ul>");
  }

  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }

  @Override
  public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }
  @Override
  public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }
  @Override
  public void doOptions(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }
  @Override
  public void doHead(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }
  @Override
  public void doTrace(HttpServletRequest request, HttpServletResponse response) throws IOException {
    doGet(request, response);
  }
  @Override
  public void destroy(){

  }
}
