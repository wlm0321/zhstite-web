<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>体检费发放数据导入</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medtijianimport/SaveAction.do?method=save"  method="post">

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/common.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window> 
<script type="text/javascript" src="medtijianimport.js"></script>
<script type="text/javascript" src="checkmedinfoStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />
	<odin:buttonForToolBar text="下载模板"  handler="otpExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
			<odin:hidden property="saveData"/>	      

<odin:groupBox title="导盘" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
</odin:groupBox>



<odin:groupBox title="导入信息" property="groupBox">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="eke054" label="年度" required="true" size ="17"/>
   </tr>
   <tr>
     <odin:hidden property="eac001"/>
     <odin:hidden property="aac001"/>
	 <odin:hidden property="aac003"/>
   </tr>
</table>
</odin:groupBox>

<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">
 	<odin:tabModel>
       <odin:tabItem title="导入发放数据列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="导入发放数据错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
 
<odin:tabCont itemIndex="tab1" >		

<odin:editgrid property="list" topBarId="myToolBar" width="790" height="400" autoFill="false" sm="row" title="导入发放数据列表" >
<odin:gridJsonDataModel>
       <odin:gridDataCol name="check"/>
       <odin:gridDataCol name="abc100"/>
       <odin:gridDataCol name="aac003"/>
       <odin:gridDataCol name="aae135"/>
       <odin:gridDataCol name="eke083"/>
 	   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn	header="selectall" width="30" gridName="list2" dataIndex="check"  edited="true" editor="checkbox" />
  	  <odin:gridColumn	header="序号" width="60" dataIndex="abc100" editor="number" edited="false"/>
	  <odin:gridColumn  header="姓名" width="60" dataIndex="aac003" editor="text" edited="false" />
 	  <odin:gridColumn  header="身份证" width="160" dataIndex="aae135" editor="text" edited="false" />
 	  <odin:gridColumn  header="发放金额" width="100" dataIndex="eke083" editor="number" edited="false" />
	  <odin:gridColumn  header="备注" width="200" dataIndex="aae013" editor="text" edited="false" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
</odin:tabCont>

<odin:tabCont itemIndex="tab2" className="">		
<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:editgrid property="list1" topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
      		   <odin:gridDataCol name="error" />
	 	       <odin:gridDataCol name="abc100"/>
		       <odin:gridDataCol name="aac003"/>
		       <odin:gridDataCol name="aae135"/>
		       <odin:gridDataCol name="eke083"/>
		 	   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn   header="错误信息" width="200" dataIndex="error" editor="text"  /> 
      <odin:gridColumn   header="序号" width="60" dataIndex="abc100" editor="number" edited="false"/>
 	  <odin:gridColumn  header="姓名" width="60" dataIndex="aac003" editor="text" edited="false" />
 	  <odin:gridColumn  header="身份证" width="160" dataIndex="aae135" editor="text" edited="false" />
 	  <odin:gridColumn  header="发放金额" width="100" dataIndex="eke083" editor="number" edited="false" />
	  <odin:gridColumn   header="备注" width="200" dataIndex="aae013" editor="text" edited="false" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
</odin:tabCont>

</odin:tab>
<iframe id="downloadURL" height="0" width="0" src=""></iframe>
<script>
	Ext.onReady(function(){
	   var date =SysParam.sysdate	;
	   document.all.eke054.value=date.format('Y') - 1;
	});
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>


