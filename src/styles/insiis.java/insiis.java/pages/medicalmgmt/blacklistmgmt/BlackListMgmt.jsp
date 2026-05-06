<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>人员限制维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="BlackListMgmt.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
</head>
<body>
<odin:base>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<tags:BasicExcelReadAndExp/>
	<tags:BasicExcelReadAndExp/>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:separator />
		<odin:buttonForToolBar text="清空(<U>Q</U>)" handler="clear" iconCls="iconToolBarBtnClear"/>
		<odin:separator />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="getInfo" iconCls="iconToolBarBtnQuery"/>
		<odin:separator />
		<odin:buttonForToolBar text="新增(<U>N</U>)" handler="addBlack" iconCls="iconToolBarBtnAdd"/>
		<odin:separator />
		<odin:buttonForToolBar text="删除(<U>C</U>)" handler="cancelBlack" iconCls="iconToolBarBtnRemove"/>
		<odin:separator />
		<odin:buttonForToolBar text="保存(<U>N</U>)" handler="saveBlack" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/blacklistmgmt/SaveInfoAction.do?method=saveInfo" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aaz308"/>
<br>
<br>
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <!-- 
			     <tags:BasicCorpInfoSimple selectSuccess="getOrgInf" dispWidth="235" />
			     -->
			     <odin:select property="eaz025" label="限制类型" codeType="EAZ025"/>
			     <odin:textEdit property="aae013" label="说明事项" width="415" colspan="4"/> 
			   </tr>
			   <tr>
			     <odin:dateEdit property="eaa032" label="有效时间点" format="Ymd" onchange="checkEaa032(this)" />
			     <odin:dateEdit property="eaa033" label="生效时间" format="Ymd" onchange="checkEaa033(this)" />
			     <odin:dateEdit property="eaa034" label="失效时间" format="Ymd" onchange="checkEaa034(this)" />
			   </tr>
			</table>
	 </odin:groupBox>
</td>
</tr>
</table>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyExcel" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
<odin:editgrid property="grid1" topBarId="myToolBar" autoFill="false" collapsible="false" rowDbClick="afterdbclick" bbarId="pagetoolbar" title="人员信息" width="767" height="300">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="eaz025"/>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="eaa033" />   
  <odin:gridDataCol name="eaa034"/>
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="aae013"/>
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="eaz026" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="黑名单事件ID" dataIndex="aaz308" hidden="true" />
  <odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" />
  <odin:gridColumn  header="限制类型" dataIndex="eaz025" codeType="eaz025" edited="false" editor="select" width="80"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="保险号"  dataIndex="eac001" width="100" editor="text" edited="true"/>
  <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="120"/>
  <odin:gridColumn  header="生效时间" dataIndex="eaa033" width="80" edited="false" editor="number"/>
  <odin:gridColumn  header="失效时间" dataIndex="eaa034" width="80" edited="false" editor="number"/>
  <odin:gridColumn  header="险种"  dataIndex="eae020" editor="select" edited="false" width="60"/>
  <odin:gridColumn  header="说明事项"  dataIndex="aae013" edited="false" editor="text" width="100"/>
  <odin:gridColumn  header="参保单位" dataIndex="aab001" width="200"/>
  <odin:gridColumn  header="黑名单标志" codeType="EAZ026" editor="select" hidden="true" edited="false" dataIndex="eaz026" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){
		//var date=SysParam.sysdate;
		//document.all.eaa032.value=date.format("Ymd");
    	//odin.setSelectValue("eaz026","1");
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

