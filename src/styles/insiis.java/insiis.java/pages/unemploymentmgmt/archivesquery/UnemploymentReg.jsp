<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="UnemploymentReg.js"></script>
<script type="text/javascript" src="retrieveRegInfoStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">

<title>失业登记</title>

<odin:head/>
<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>
<table width="98%" align="center">
<odin:gridSelectColJs name="ejc004" codeType="EJC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ajc093" codeType="AJC093"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc005" codeType="EJC005"></odin:gridSelectColJs>
<odin:grid property="gridItem"  title="待遇信息" width="750" autoFill="false" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="ejc004" />
  <odin:gridDataCol name="ejc001" />
  <odin:gridDataCol name="ajc093" />
  <odin:gridDataCol name="ejc006" />
  <odin:gridDataCol name="ajc092" />
  <odin:gridDataCol name="ajc090" />
  <odin:gridDataCol name="ejc009" />
  <odin:gridDataCol name="ejc005" />
  <odin:gridDataCol name="eac053" />
  <odin:gridDataCol name="aae005" />
  <odin:gridDataCol name="eac101" />
  <odin:gridDataCol name="aae006" />   
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="100"/>
  <odin:gridColumn  header="失业类型" dataIndex="ejc004" codeType="EJC004" editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="100"/>
  <odin:gridColumn  header="失业原因" dataIndex="ajc093" codeType="AJC093" edited="false" editor="select" width="100"/>
  <odin:gridColumn  header="农民工缴费月数" dataIndex="ejc006" width="100"/>
  <odin:gridColumn  header="城镇工缴费月数" dataIndex="ajc092" width="100"/>
  <odin:gridColumn  header="失业时间" dataIndex="ajc090" width="100"/>
  <odin:gridColumn  header="就业时间" dataIndex="ejc009" width="100"/>
  <odin:gridColumn  header="失业登记状态" dataIndex="ejc005" codeType="EJC005" edited="false" editor="select" width="100"/>
  <odin:gridColumn  header="终止合同编号" dataIndex="eac053" width="100"/>
  <odin:gridColumn  header="联系电话" dataIndex="aae005" width="100"/>
  <odin:gridColumn  header="手机" dataIndex="eac101" width="150"/>
  <odin:gridColumn  header="联系地址" dataIndex="aae006" width="150"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
</table>
<script>
	Ext.onReady(function(){
		retrieveUnemployRegInfo();
	});
</script>
</odin:base>
</body>



