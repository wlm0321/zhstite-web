<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>谈判药品纳入门慢、门特支付情况表目录维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/negotiationsdrugsitemmgmt2/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="NegotiationsDrugsItemMgmt2.js"></script>
 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:grid property="grid1" autoFill="true" topBarId="myToolBar1" title="谈判药品纳入门慢、门特支付情况表目录列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
		<odin:gridDataCol name="aaz254" />
		<odin:gridDataCol name="aaz239" />
		<odin:gridDataCol name="ake001" />
		<odin:gridDataCol name="ake002" />
		<odin:gridDataCol name="aka070" />
		<odin:gridDataCol name="aae030" />
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="aae100" />
		<odin:gridDataCol name="aae013" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
		<odin:gridRowNumColumn />
		<odin:gridColumn  header="目录ID"  dataIndex="aaz254" hidden="true"/>
		<odin:gridColumn  header="序号" dataIndex="aaz239" width="20" />
		<odin:gridColumn  header="药品编码" dataIndex="ake001" width="100" />
		<odin:gridColumn  header="药品名称" dataIndex="ake002" />
		<odin:gridColumn  header="剂型" dataIndex="aka070" />
		<odin:gridColumn  header="开始时间"  dataIndex="aae030" />	
		<odin:gridColumn  header="结束时间" dataIndex="aae031" />
		<odin:gridColumn  header="有效标志"  dataIndex="aae100" editor="select" codeType="AAE100" />
		<odin:gridColumn  header="备注"  dataIndex="aae013" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr><td>
<odin:groupBox title="谈判药品纳入门慢、门特支付情况表目录基本信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut />
     <odin:textEdit property="aaz239" label="序号"   required="true"  />
     <odin:textEdit property="ake001" label="药品编码" required="true" />
   	 <odin:textEdit property="ake002" label="药品名称" required="true" />
   <tr>
    <odin:textEdit property="aka070" label="剂型" />
    <odin:textEdit property="aae030" label="开始时间" required="true"/>
    <odin:textEdit property="aae031" label="结束时间" />   
   </tr>
   <tr>
    <odin:select property="aae100" label="有效标志" required="true" codeType="aae100"/>
    <odin:textEdit property="aae013" label="备注" colspan="4" size="72"/>
	
    <odin:hidden property="aaz254"/>
    <odin:hidden property="biaoji"/>
   
   </tr>

</table>
</odin:groupBox> 
</td>
</tr>
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		query2();		
	});
</script>
</odin:base>
</body>
</html>

