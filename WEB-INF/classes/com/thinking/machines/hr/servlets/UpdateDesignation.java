package com.thinking.machines.hr.servlets;
import com.thinking.machines.hr.dl.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class UpdateDesignation extends HttpServlet{
public void doGet(HttpServletRequest request,HttpServletResponse response){
PrintWriter pw=null;
String title="";
int code=0;
try{
pw=response.getWriter();
title=request.getParameter("title");
if(title==null){
sendBackView(response);
return;
}
try{
code=Integer.parseInt(request.getParameter("code"));
}
catch(NumberFormatException nfe){
sendBackView(response);
return;
}
DesignationDTO designation=new DesignationDTO();

designation.setCode(code);
designation.setTitle(title);
DesignationDAO designationDAO=new DesignationDAO();
designationDAO.update(designation);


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
pw.println("Designation updated<br><br>");
pw.println("<form action='/styleone/designationView'>");
pw.println("<button type='submit'>Ok</button>");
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
pw.println("return true;"); 
pw.println("}");
pw.println("function cancelEditing(){");
pw.println("document.getElementById('cancelEditingForm').submit();");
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
pw.println("<div style='height:50vh;margin:3px;float:left;padding:5px;border:1px ");
pw.println("solid");
pw.println("black;overflow:scroll'>");
pw.println("<b>Designation</b><br>");
pw.println("<a href='/styleone/employeeView'>Employees</a><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<div style='height:50vh;margin-left:115px;margin-right:5px;margin-");
pw.println("bottom:5px;margin-top:5px;padding:5px;border:1px solid ");
pw.println("black;overflow:scroll'>");
pw.println("<h3>Designation(Edit module)</h3>");
pw.println("<form method='post' action='/styleone/updateDesignation' onsubmit='return validateForm(this)'>");
pw.println("Designation");
pw.println("<input type='hidden' id='code' name='code' value='"+code+"'>");
pw.println("<input type='text' id='title' name='title' maxlength='35' size='36' value='"+title+"' ><br>");
pw.println("<span id='titleErrorSection' style='color:red'></span>");
pw.println("<button type='submit'>Update</button>");
pw.println("<button type='Button' onclick='cancelEditing()'>Cancel</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<div>");
pw.println("<div style='width:90hw;height:auto;margin:18px;text-align:center;border:1px solid black'>");
pw.println("&copy;HR Hub2024");
pw.println("</div>");
pw.println("</div>");
pw.println("<form id='cancelEditingForm' action='/styleone/designationView'></form>");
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
private void sendBackView(HttpServletResponse response){
try{
DesignationDAO designationDAO;
designationDAO=new DesignationDAO();
List<DesignationDTO>designations;
designations=designationDAO.getAll();
 PrintWriter pw=response.getWriter();
response.setContentType("text/html");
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
pw.println("<div style='height:50vh;margin:3px;float:left;padding:5px;border:1px solid black;overflow:scroll'>");
pw.println("<a href='/styleone/designationView'>Designation</a><br>");
pw.println("<a href='/styleone/employeeView'>Employees</a>");
pw.println("</div>");

pw.println("<div style='height:50vh;margin-left:115px;margin-right:5px;margin-bottom:5px;margin-top:5px;padding:5px;border:1px solid black;overflow:scroll'>");
pw.println("<h2>Add New Designation</h2>");
pw.println("<table border='1'>");
pw.println("<thead>");
pw.println("<tr>");
pw.println("<th colspan='4' style='text-align:right;padding:2px;overflow:scroll'><a href='/styleone/AddDesignation.html'>Add new Designation</a></th>");
pw.println("</tr>");

pw.println("<thead>");
pw.println("<tr>");
pw.println("<th style='width:100px;text-align:center'>S.no</th>");
pw.println("<th style='width:250px;text-align:center'>Designation</th>");
pw.println("<th style='width:150px;text-align:center'>Edit</th>");
pw.println("<th style='width:150px;text-align:center'>Delete</th>");
pw.println("</tr>");
pw.println("</thead>");
pw.println("<tbody>");

int x;
DesignationDTO designationDTO;
int code;
String title;
int sno=0;
for(x=0;x<designations.size();x++){
sno++;
designationDTO=designations.get(x);
code=designationDTO.getCode();
title=designationDTO.getTitle();

pw.println("<tr>");
pw.println("<td style='text-align:right'>"+sno+".</td>");
pw.println("<td>"+title+"</td>");
pw.println("<td style='text-align:center'><a href='/styleone/editDesignation?code="+code+"'>Edit</a></td>");
pw.println("<td style='text-align:center'><a href='/styleone/confirmDeleteDesignation?code="+code+"'>Delete</a></td>");
pw.println("</tr>");

}
pw.println("</tbody>");
pw.println("</table>");
pw.println("</div>");
pw.println("<div>");
pw.println("<div style='width:90hw;height:auto;margin:18px;text-align:center;border:1px solid black'>&copy;HR Hub2024");
pw.println("</div>");
pw.println("</div>");
pw.println("</body>");
pw.println("</html>");


}
catch(DAOException daoException){
System.out.println(daoException.getMessage());
}
catch(Exception exception){
System.out.println(exception.getMessage());
}


}

}