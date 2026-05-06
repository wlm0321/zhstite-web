<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>TestAdd</title>
<odin:head/>
<odin:MDParam/>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/jinwei/testAdd.js"></script>
</head>

<body>
<odin:base>
<odin:form action="/pages/jinwei/userAction.do?method=add" method="post">
<tags:BasicMedSearch/>
<odin:window src="/sys/excel/impExcelWindow.jsp" title="导入Excel数据" id="impWin" height="160"></odin:window>
<odin:window src="/sys/excel/expExcelWindow.jsp" title="导出Excel数据" id="expWin" height="160"></odin:window>
<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="<h3>业务输入区</h3>"/>
	<odin:fill/>
	<odin:buttonForToolBar text="导入" handler="doImpExcelData"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="导出" handler="doEmpExcelData"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="切换(shift+C)" tooltip="人员编辑和人员信息两表格间切换"  handler="doGridChange" icon="../../images/icon/i_2.gif" cls="x-btn-text-icon"/>
	<odin:buttonForToolBar text="过滤数据" handler="doSetData" icon="../../basejs/ext/resources/images/default/dd/drop-yes.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="取消过滤" handler="doGetAllData" icon="../../basejs/ext/resources/images/default/dd/drop-add.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="打印单据"  handler="doIsPrint" icon="../../images/i_print.gif" cls="x-btn-text-icon"/>
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar isLast="true" text="保存(S)"  handler="doSave" icon="../../images/icon/i_2.gif" cls="x-btn-text-icon"/>
</odin:toolBar>


<div id="userFormContent">
	<table width="100%">
		<tr>
			<td height="8"  colspan="6"></td>
		</tr>
		<tr>
	    	<odin:textIconEdit property="usercode" required="true" label="个人编码" onblur="doQueryByCommQ(this.value);//doQuery(this.value);"></odin:textIconEdit>
	    	<odin:textEdit property="useridcard" label="身份证号码" maxlength="20" invalidText="身份证号码有误！" validator="doCheckIDCard"></odin:textEdit>
	        <odin:textEdit property="username" label="姓名" required="true" maxlength="6"></odin:textEdit>
		</tr>
		<tr>                             
			<odin:dateEdit property="userbirthday" label="出生日期" required="true"></odin:dateEdit>
			<odin:select property="usersex" required="true" editor="false" label="性别"  data="['1', '1&nbsp;&nbsp;&nbsp;&nbsp;男'],['2', '2&nbsp;&nbsp;&nbsp;&nbsp;女']"></odin:select>
		</tr>
		<tr>
			<td height="4" colspan="6"></td>
		</tr>
	</table>		
</div>
<odin:panel contentEl="userFormContent" property="userInfoPanel" topBarId="btnToolBar"></odin:panel>
<odin:hidden property="id"/>
</odin:form>

<odin:toolBar property="gridToolBar">
	<odin:buttonForToolBar isLast="true" text="删除"  handler="doIsDelete" icon="../../images/icon/i_2.gif" cls="x-btn-text-icon"/>
</odin:toolBar>

<odin:gridWithPagingTool collapsible="true" topToolBar="gridToolBar" sm="checkbox" filterFunc="doFilterData"  autoFill="false"  rowClick="doRDbClick" forceNoScroll="false" url="/common/pageQueryAction.do?method=query" property="usergrid" isFirstLoadData="false" pageSize="15" title="人员信息表" width="781" height="380">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="id" />
  <odin:gridDataCol name="usercode" />
  <odin:gridDataCol name="useridcard" />
  <odin:gridDataCol name="username" />
  <odin:gridDataCol name="userbirthday"/>
  <odin:gridDataCol name="usersex" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridSmColumn />
  <odin:gridColumn renderer="changeToUrl" header="人员编码" width="160" dataIndex="usercode" />
  <odin:gridColumn header="身份证号码" align="center" width="160" dataIndex="useridcard" />
  <odin:gridColumn header="姓名" align="center" width="160" dataIndex="username" />
  <odin:gridColumn renderer="doFormatBirthDay" align="center" header="出生日期"  width="160" dataIndex="userbirthday" />
  <odin:gridColumn renderer="doAccUserSex" align="center" width="100" header="性别" dataIndex="usersex" isLast="true"/>
</odin:gridColumnModel>		
</odin:gridWithPagingTool>


<odin:toolBar property="editToolBar">
  <odin:buttonForToolBar isLast="true" text="增加编辑行" cls="x-btn-text-icon" handler="doAddRowForEdit" icon="../../basejs/ext/resources/images/default/dd/drop-add.gif" cls="x-btn-text-icon" tooltip="增加一可编辑行"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="usersex" selectData="['1', '1&nbsp;&nbsp;&nbsp;&nbsp;男'],['2', '2&nbsp;&nbsp;&nbsp;&nbsp;女']"></odin:gridSelectColJs>
<odin:editgrid property="addUsersGrid" topBarId="editToolBar" collapsible="true" collapsed="true"  title="人员编辑区" width="781" height="370">
<odin:gridDataModel>
  <odin:gridDataCol name="id" />
  <odin:gridDataCol name="usercode"/>
  <odin:gridDataCol name="useridcard"/>
  <odin:gridDataCol name="username"/>
  <odin:gridDataCol name="userbirthday" type="date"/>
  <odin:gridDataCol name="usersex" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn dataIndex="id" hidden="true"></odin:gridColumn>
  <odin:gridColumn renderer="changeToUrl" header="人员编码" width="160" dataIndex="usercode" editor="text" />
  <odin:gridColumn header="身份证号码" align="center" width="160" dataIndex="useridcard" editor="text" />
  <odin:gridColumn header="姓名" align="center" width="160" dataIndex="username" editor="text" />
  <odin:gridColumn align="center" header="出生日期"  width="160" dataIndex="userbirthday" editor="date" />
  <odin:gridColumn renderer="doAccUserSex" align="center" width="100" header="性别" dataIndex="usersex" editor="select" selectData="['1', '1&nbsp;&nbsp;&nbsp;&nbsp;男'],['2', '2&nbsp;&nbsp;&nbsp;&nbsp;女']" isLast="true"/>
</odin:gridColumnModel>	
<odin:griddata>
        ['','','','','',''],
        ['','','','','',''],
        ['','','','','',''],
        ['','','','','',''],
        ['','','','','','']
</odin:griddata>		
</odin:editgrid>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" shift="true" fn="doGridChange"></odin:keyMapItem>
	<odin:keyMapItem key="S" fn="doSave" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<script>
Ext.onReady(function(){
    doGetUserGridData();
    Ext.getCmp('addUsersGrid').hide();
});
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="<h3>业务输入区</h3>"/>
	<odin:fill/>
	<odin:buttonForToolBar text="切换(shift+C)" tooltip="人员编辑和人员信息两表格间切换"  handler="doGridChange" icon="../../images/icon/i_2.gif" cls="x-btn-text-icon"/>
	<odin:buttonForToolBar text="过滤数据" handler="doSetData" icon="../../basejs/ext/resources/images/default/dd/drop-yes.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="取消过滤" handler="doGetAllData" icon="../../basejs/ext/resources/images/default/dd/drop-add.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
	<odin:buttonForToolBar text="打印单据"  handler="doIsPrint" icon="../../images/i_print.gif" cls="x-btn-text-icon"/>
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar isLast="true" text="保存(S)"  handler="doSave" icon="../../images/icon/i_2.gif" cls="x-btn-text-icon"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
</odin:base>
<odin:response onSuccess="doSuccess"/>
</body>
</html>

