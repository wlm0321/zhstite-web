<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="batchciviladminreg.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="saveExcelToKl61Stub.js"></script>
<script type="text/javascript" src="saveInfoToKc61Stub.js"></script>
</head>
<body >
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:groupBox title="盘片导入(盘片格式<姓名><身份证> <人员类别> <待遇险种类别><待遇开始日期>)">
	<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <td><input type="file" id="upfile" name="upfile" size="70" onchange="showgridinfo()"/></td>
	   </tr>			    		   
	</table>
	<odin:hidden property="grid"/>
</odin:groupBox>

<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
<odin:editgrid property="personinfo"  title="申报人员信息" width="786" height="370" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="akc021"/>
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="aae030"/>
  <odin:gridDataCol name="aae031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="personinfo"  dataIndex="check" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="人员类别" dataIndex="akc021" width="80" codeType="AKC021" editor="select"/>
  <odin:gridColumn  header="待遇险种类别" dataIndex="eae020" width="80" codeType="EAE020" editor="select"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="结束日期" dataIndex="aae031" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
</body>
</html>

