<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	//String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>公务员困难补助复审</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="payForServantVerify.js"></script>
<script>
	function doSave(){
		alert('按钮单击事件触发！');     
	}
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	
	<odin:buttonForToolBar  text="审核通过(<U>S</U>)"  handler="doAudit" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)"  handler="unAudit" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="打印(<U>P</U>)" handler="doSave" />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
		     <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名"  /> 
			 <odin:textEdit property="aae135" label="身份证号"  />	
		   </tr> 
		   <tr>
		     <odin:textEdit property="aae001" label="年度" value="2007" required="true" width="145" /> 
		     <td align="left" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox>  
   </td>
</tr>	
</table>

	<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforservantverify/AuditAction.do?method=audit" method="post">
		<odin:hidden property="flag" />
		<odin:gridSelectColJs name="aae016" codeType="aae016"/>
		<odin:editgrid property="gridReiExp" width="768" height="400" autoFill="false" title="公务员补助信息">
			<odin:gridJsonDataModel>
				 <odin:gridDataCol name="check"/>			
				 <odin:gridDataCol name="ekz009" />
				 <odin:gridDataCol name="eac001" />
				 <odin:gridDataCol name="aac003" />
				 <odin:gridDataCol name="elc007" type="float"/>
				 <odin:gridDataCol name="aae013" />
				 <odin:gridDataCol name="aae011" />	
				 <odin:gridDataCol name="aae036" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridReiExp" editor="checkbox"  edited="true"/>
				<odin:gridColumn  header="年度补助结算号" dataIndex="ekz009" width="100"/>
				<odin:gridColumn  header="社保编号" dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
				<odin:gridColumn  header="补助金额" dataIndex="elc007" width="100"/>
				<odin:gridColumn  header="补助原因" dataIndex="aae013" width="100"/>
				<odin:gridColumn  header="经办人" dataIndex="aae011" width="100"/>
				<odin:gridColumn  header="经办日期" dataIndex="aae036" isLast="true" width="100"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
			{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

