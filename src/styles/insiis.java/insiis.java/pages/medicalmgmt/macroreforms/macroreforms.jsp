<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>病种付费标准维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/macroreforms/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="macroreforms.js"></script>

 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	  <odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增收费项目(<U>N</U>)"  handler="save2"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:gridSelectColJs name="ake001" codeType="AKE001_BZ"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka120" codeType="AKA120_BZ"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:grid property="grid1" autoFill="true" topBarId="myToolBar1" title="病种付费列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
        <odin:gridDataCol name="aaz321" />
		<odin:gridDataCol name="aka120" />
		<odin:gridDataCol name="aka121" />
		<odin:gridDataCol name="ake001" />
		<odin:gridDataCol name="ake002" />
		<odin:gridDataCol name="ake101" />
		<odin:gridDataCol name="ake102" />
		<odin:gridDataCol name="aae030" />
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="eke008" />
		<odin:gridDataCol name="aae100" />
		<odin:gridDataCol name="aae013" isLast="true"/>     
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
		<odin:gridColumn  header="病种付费ID" dataIndex="aaz321" width="70"/>
		<odin:gridColumn  header="疾病编码" dataIndex="aka120" editor="select" width="70" codeType="AKA120_BZ"/>
		<odin:gridColumn  header="疾病名称" dataIndex="aka121" width="70"/>
		<odin:gridColumn  header="手术编码" dataIndex="ake001" width="70" editor="select" codeType="AKE001_BZ"/>
		<odin:gridColumn  header="手术名称" dataIndex="ake002" width="70" />
		<odin:gridColumn  header="CQ、CG材料编码" dataIndex="ake101" width="70" />
		<odin:gridColumn  header="CQ、CG材料名称" dataIndex="ake102" width="70" />
		<odin:gridColumn  header="开始时间"  dataIndex="aae030" width="70" />	
		<odin:gridColumn  header="结算时间" dataIndex="aae031" width="70"/>
		<odin:gridColumn  header="支付标准" dataIndex="eke008" width="70"/>
		<odin:gridColumn  header="状态"  dataIndex="aae100" editor="select" width="70" codeType="AAE100" />
		<odin:gridColumn  header="备注" dataIndex="aae013" width="70" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr><td>
<odin:groupBox title="收费项目基本信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut />
    <odin:hidden property="aaz321"/>
    <odin:hidden property="aae014"/>
    <odin:hidden property="aae015"/>
    <odin:hidden property="biaoji"/>  
     <odin:select property="aka120" label="疾病编码"  onblur="getIme1()"  required="true" codeType="AKA120_BZ" />
   	 <odin:textEdit property="aka121" label="疾病名称" required="true" readonly="true"/>
   <tr>
     <odin:select  property="ake001" label="手术编码" codeType="AKE001_BZ" onchange="getAke002()"  required="true"/>
     <odin:textEdit property="ake002" label="手术名称"  readonly="true" required="true"/>
  
   
   </tr>
   <tr>
     <odin:textEdit  property="ake101" label="CQ、CG材料编码"  />
     <odin:textEdit property="ake102" label="CQ、CG材料名称"  />
  
   
   </tr>
   <tr> 
     
   	<odin:dateEdit property="aae030" label="开始时间"   onkeydown="doTab(this)" onblur="doTime(this)" required="true" />
	<odin:dateEdit property="aae031" label="结算时间" onkeydown="doTab(this)" onblur="doTime(this)" />
   </tr>
   <tr>
   
    <odin:textEdit property="eke008" label="支付标准"   required="true"/>   
   <odin:select property="aae100" label="有效标志" required="true"   codeType="AAE100"/>
	
   
   </tr>
   <tr>
   
    <odin:textEdit property="aae013" label="备注"   />   
	
   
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

