<% 
String choice = request.getParameter("redCurrency");
String pageUrl = "";

switch(choice){
case "d":
	pageUrl="doller";
	break;
	
case "p":
	pageUrl="pound";
	break;
}

<jsp:forward page="---"></jsp:forward>


%>