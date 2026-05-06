<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休包干费节余发放人员明细</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
 <script type="text/javascript" src="payForHrAndRslbVerifyDetail.js"></script>
<script type="text/javascript" src="queryDetailDeptStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>   

 
 

<odin:hidden property="grid1Data" />
<odin:hidden property="flag" />
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eka024" codeType="eka024"/>
<odin:grid property="grid1" autoFill="false" title="离休人员包干费信息" width="778" height="380">
<odin:gridJsonDataModel>
   
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aab004"/>
   <odin:gridDataCol name="elc007" isLast="true" />
  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  
   <odin:gridColumn  header="人员编码" dataIndex="eac001"    width="100"/>
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
  <odin:gridColumn  header="aac001" dataIndex="aac001"   hidden="true"  width="70"/>
   <odin:gridColumn  header="单位名称" dataIndex="aab004"     width="120"/>
  <odin:gridColumn  header="领取包干费" dataIndex="elc007"  edited="true" isLast="true" width="70"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>    
        {
	        data:[]       
	    }
</odin:gridJsonData>		
</odin:grid>
 
<script type="text/javascript">

Ext.onReady(function(){
	  
 var query={}
query.ekz009='<%=request.getParameter("ekz009")%>'; 
query.aae016='<%=request.getParameter("aae016")%>'; 
 
	 queryDetailDept(query,succ,null);   
	   
	});

</script>
</odin:base>
</body>
</html>

