<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String str = "가나다";
request.setAttribute("aaa", str); //request가 있어야 표현언어를 쓸 수 있는건가?
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
${greaterThan = (a,b) -> a > b ? true : false;''} <!-- ''이거하면 출력안함 -->
${greaterThan(10, 30)}
${aaa }
</body>
</html>