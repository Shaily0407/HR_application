package com.thinking.machines.hr.servlets;
import com.thinking.machines.hr.dl.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class AddDesignation extends HttpServlet{
public void doGet(HttpServletRequest request,HttpServletResponse response){
PrintWriter pw=null;
try{
pw=response.getWriter();
String title=request.getParameter("title");
DesignationDTO designation=new DesignationDTO();
designation.setTitle(title);
DesignationDAO designationDAO=new DesignationDAO();
designationDAO.add(designation);


pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>HR Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<div style='width:90hw;height:auto;border:1px solid black'>");
pw.println("<div style='margin:5px;width:90hw;height:auto;border:1px solid black'>");
pw.println("<img src='/styleone/images/logo2.png' style='float:left'>");
pw.println("<div style ='margin-top:9px;margin-bottom:9px;font-size:40pt'>HR Hub");
pw.println("</div>");
pw.println("</div>");
pw.println("<div style='width:90hw;height:70vh;margin:5px;border:1px solid black'>");
pw.println("<div style='height:50vh;margin:3px;float:left;padding:5px;border:1px solid black'>");
pw.println("<a href='/styleone/designationView'>Designation</a><br>");
pw.println("<a href='/styleone/employeeView'>Employees</a>");
pw.println("</div>");
pw.println("<div style='height:50vh;margin-left:115px;margin-right:5px;margin-bottom:5px;margin-");
pw.println("top:5px;padding:5px;border:1px solid black;overflow:scroll'>");
pw.println("<h1>Notification</h1>");
pw.println("Designation added<br><br>");
pw.println("<form action='/styleone/AddDesignation.html'>");
pw.println("<button type='submit'>Yes</button>");
pw.println("</form>");
pw.println("<form action='/styleone/index.html'>");
//index ki jagan shyd designationsView aayega
pw.println("<button type='submit'>No</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<div>");
pw.println("<div style='width:90hw;height:auto;margin:18px;text-align:center;border:1px solid"); pw.println("black'>&copy;HR"); 
pw.println("Hub2024");
pw.println("</div>");
pw.println("</div>");
pw.println("</body>");
pw.println("</html>");


}
catch(DAOException daoException){

pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("function validateForm(frm){");
pw.println("var title=frm.title.value.trim();");
pw.println("var titleErrorSection=document.getElementById('titleErrorSection');");
pw.println("if(title.length==0){");
pw.println("titleErrorSection.innerHTML='required';");
pw.println("frm.title.focus();");
pw.println("return false;");
pw.println("}");
pw.println("return true; "); 
pw.println("}");
pw.println("function cancelAddition(){");
pw.println("document.getElementById('cancelAdditionForm').submit();");
pw.println("}");
pw.println("</script>");
pw.println("</head>");
pw.println("<body>");
pw.println("<div style='width:90hw;height:auto;border:1px solid black'>");
pw.println("<div style='margin:5px;width:90hw;height:auto;border:1px solid black'>");
pw.println("<img src='/styleone/images/logo2.png' style='float:left'>");
pw.println("<div style ='margin-top:9px;margin-bottom:9px;font-size:40pt'>HR Hub");
pw.println("</div>");
pw.println("</div>");
pw.println("<div style='width:90hw;height:70vh;margin:5px;border:1px solid black'>");
pw.println("<div style='height:50vh;margin:3px;float:left;padding:5px;border:1px solid black'>");
pw.println("<b>Designation</b><br>");
pw.println("<a href='/styleone/employeeView'>Employees</a><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<div style='height:50vh;margin-left:115px;margin-right:5px;margin-bottom:5px;margin-");
pw.println("top:5px;padding:5px;border:1px solid black'>");
pw.println("<h3>Designation(add module)</h3>");
pw.println("<form action='/styleone/addDesignation' onsubmit='return validateForm(this)'>");
pw.println("Designation");
pw.println("<input type='text' id='title' name='title' maxlength='35' size='36'><br>");
pw.println("<span id='titleErrorSection' style='color:red'></span>");
pw.println("<button type='submit'>Add</button>");
pw.println("<button type='Button' onclick='cancelAddition()'>Cancel</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<div>");
pw.println("<div style='width:90hw;height:auto;margin:18px;text-align:center;border:1px solid"); pw.println("black'>&copy;HR ");
pw.println("Hub2024");
pw.println("</div>");
pw.println("</div>");
pw.println("<form id='cancelAdditionForm' action='/styleone/designationView'></form>");
pw.println("</body>");
pw.println("</html>");

}
catch(Exception exception){
System.out.println(exception);
}

}
public void doPost(HttpServletRequest request,HttpServletResponse response){
doGet(request,response);
}

}