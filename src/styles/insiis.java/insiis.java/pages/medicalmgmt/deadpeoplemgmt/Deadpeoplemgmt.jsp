<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员管理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Deadpeoplemgmt.js"></script>
<script type="text/javascript" src="QueryStub.js"></script>
<script type="text/javascript" src="doChexiaoStub.js"></script>
</head>
<body>
<odin:base> 

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar text="查询" handler="doQuery"  iconCls="iconToolBarBtnQuery" />
	<odin:separator />
	<odin:buttonForToolBar text="修改" handler="doUpdate" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="撤销" handler="doDel" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicEmpInfo   onPersonSelected="checkRetrieAdminAudit" />
<odin:form styleId="aa" action="/com/insigma/siis/local/module/medicalmgmt/deadpeoplemgmt/DoUpdateAction.do?method=doUpdate" method="post">

<odin:groupBox title="登记信息">
<table border="0" id="myform3" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
      <odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
      <odin:textEdit property="aae135" label="身份证" readonly="true"></odin:textEdit>
      <odin:select property="aae100" codeType="AAE100" label="有效标志" required="true"></odin:select>
   </tr>
   <tr>
     <odin:dateEdit property="aae030" label="开始时间" required="true" format="Ymd"></odin:dateEdit>
     <odin:dateEdit property="aae031" label="结束时间" format="Ymd"></odin:dateEdit>
     
   </tr>
   <tr>
      <odin:textarea property="aae013" label="备注" colspan="4"></odin:textarea>
   </tr>
   <tr>
      <odin:hidden property="aac001"/>
      <odin:hidden property="eac001"/>
      <odin:hidden property="akc058"/>
      <odin:hidden property="flag"/>
      <odin:hidden property="digest"/>
   </tr>  
</table>
</odin:groupBox>  
</odin:form>

<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>

<odin:editgrid property="grid1" sm="checkbox" bbarId="pageToolbar" rowDbClick="doDbClick" pageSize="50" autoFill="false"  title="登记明细信息" collapsible="false" width="780" height="360" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
<odin:gridJsonDataModel>
      <odin:gridDataCol name="akc058" />
      <odin:gridDataCol name="aac001" />
      <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aae135" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="" dataIndex="akc058" hidden="true" width="70" />
	  <odin:gridColumn  header="" dataIndex="aac001" hidden="true" width="70" />
	  <odin:gridColumn  header="姓名" dataIndex="aac003"  width="80"/>
	  <odin:gridColumn  header="身份证" dataIndex="aae135"  width="160"/>
	  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80"/>
	  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="有效标志" dataIndex="aae100"  codeType="aae100"  editor="select" edited="false"  width="120"/>
	  <odin:gridColumn  header="经办人" dataIndex="aae011"  width="70"/>
	  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="70"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" width="120"  isLast="true" />
	 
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


