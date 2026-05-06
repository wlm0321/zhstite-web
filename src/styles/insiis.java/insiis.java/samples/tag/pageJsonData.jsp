<%@ page contentType="text/html; charset=gb2312" language="java" import="java.sql.*" errorPage="" %>
<%
    System.out.println("start:"+request.getParameter("start"));
    System.out.println("limit:"+request.getParameter("limit"));
    System.out.println("test:"+request.getParameter("test"));
    if(request.getParameter("test")!=null){ 	
    	System.out.println(java.net.URLDecoder.decode(request.getParameter("test"),"UTF-8"));
    }
%>
 {
     'totalCount':200,
	 'data':[{'id':1,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':2,'company':'公司2','price':22.0,'change':54,'lastChange':'最后的改变1'},
	 {'id':3,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':4,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':5,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':6,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':7,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':8,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':9,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':10,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':11,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':12,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'},
	 {'id':13,'company':'公司1','price':20.0,'change':12,'lastChange':'最后的改变'}
	 ]
 }


