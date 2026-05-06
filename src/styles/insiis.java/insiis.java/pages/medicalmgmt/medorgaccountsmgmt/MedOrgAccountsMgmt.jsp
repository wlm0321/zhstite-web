<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构银行帐号维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="MedOrgAccountsMgmt.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');      
			  }
</script>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medorgaccountsmgmt/SaveAction.do?method=save" method="post">
<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="akb020" label="定点机构编码"/>   
	 <odin:textEdit property="aae044" label="定点机构名称" />
	 <odin:select property="aka101" codeType="aka101" label="等级" disabled="false" ></odin:select>  
   </tr>
   <tr>
	 <odin:select property="akb023" codeType="AKB023" label="类别" disabled="false" ></odin:select>  
	 <odin:dateEdit property="aae030" label="开始时间" format="Y-m-d" onkeydown="doTab(this)" onblur="doAae031(this)"/>
     <odin:dateEdit property="aae031" label="结束时间" format="Y-m-d" onkeydown="doTab(this)" onblur="doAae031(this)" />
	 <odin:hidden property="aka020" />
	 <!-- <odin:textEdit property="aka020" label="拼音简码"/> -->
	 <odin:hidden property="aka021" />
	 <!-- <odin:textEdit property="aka021" label="五笔简码"/> -->
   </tr>
   <tr>
    <odin:select property="akb022" codeType="AKB022" label="医疗机构类型" filter="aaa102 in ('1','4')" value="1"/>
    
    
     <td colspan="4"></td>
	 <td align="right"><odin:button text="查 询" handler ="findMedOrg" /></td>
   </tr>
</table>
</odin:groupBox> 
 
<odin:gridSelectColJs name="aka101" codeType="aka101"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb023" codeType="akb023"></odin:gridSelectColJs>

<odin:hidden property="grid1Data"/>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyLee" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
	<odin:grid  autoFill="false" property="grid1" topBarId="myToolBar" title="医疗机构列表" width="780" height="250" rowDbClick="doDbClick">
		<odin:gridDataModel >
		 
		  <odin:gridDataCol name="aaz107" />
		  <odin:gridDataCol name="akb020" />
		  <odin:gridDataCol name="aae044" />
		  <odin:gridDataCol name="aka101" />
		  <odin:gridDataCol name="akb023" />
		  <odin:gridDataCol name="aae008" />
		  <odin:gridDataCol name="aae009" />		
		  <odin:gridDataCol name="aae010" isLast="true" />
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  
		  <odin:gridColumn  header="定点ID" dataIndex="aaz107" hidden="true" width="80"/>
		  <odin:gridColumn  header="定点机构编码" dataIndex="akb020" width="90"/>
		  <odin:gridColumn  header="定点机构名称" dataIndex="aae044" width="180"/>
		  <odin:gridColumn  header="等级" dataIndex="aka101" codeType="aka101" editor="select" width="60"/>
		  <odin:gridColumn  header="类别" dataIndex="akb023" codeType="akb023" editor="select" width="80"/>
		  <odin:gridColumn  header="银行名称" dataIndex="aae008"  width="100"/>
		  <odin:gridColumn  header="户名" dataIndex="aae009" width="120"/>
		  <odin:gridColumn  header="银行帐号" dataIndex="aae010" isLast="true" width="150"/>
		</odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
	</odin:grid>

<odin:groupBox title="银行帐号信息">
<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="aae0441" label="定点机构名称" />   
	 <odin:textEdit property="aae008"   label="银行名称" size="45"  required="true"  />    

	 <odin:hidden property="aaz107" />
   </tr>
   <tr>     <odin:textEdit property="aae009" label="户名" required="true" />   
	 <odin:textEdit property="aae010" label="银行账号"  required="true"  size="45" />
	 </tr>
</table>
</odin:groupBox> 
</odin:form>
</odin:base>
</body>
</html>

