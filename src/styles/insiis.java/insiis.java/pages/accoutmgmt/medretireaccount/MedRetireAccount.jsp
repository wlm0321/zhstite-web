<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MedRetireAccount.js"></script>
<script type="text/javascript" src="findPersonInfoStub.js"></script>
<script type="text/javascript" src="getPerOrgInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/medretireaccount/SaveAction.do?method=save" method="post">
<tags:ShortcutKey/>
		<table>
			<tr>
				 <td height="26" >&nbsp;</td>
			</tr>
       </table>
	    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
				isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared="" />
		<odin:groupBox title=" 单位信息">
				<table>
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo"
							dispWidth="540" selectFailure="orgSearch"/>
					</tr>
					</table>
					<table>
					<tr>
					   <odin:dateEdit property="begin" format="Ym" label="开始年月" onchange="setDate()"/>
					   <odin:dateEdit property="end" format="Ym" label="&nbsp;&nbsp;&nbsp;结束年月" onchange="setDate()"/>
					   <odin:textEdit property="aae180new" label="&nbsp;&nbsp;补划基数" onchange="changeAae180()"/>
					   <odin:checkbox property="checked" label="补差额"></odin:checkbox>
					   <odin:hidden property="flag"/>
					</tr>
				</table>
	   </odin:groupBox>
  <div id="div_grid1"></div>  
    <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove" cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
  </odin:toolBar>      
	   <odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>	   
	   <odin:editgrid  property="grid" title="退休人员信息"  collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="780" height="470" pageSize="200">
	   <odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aae180" />
				<odin:gridDataCol name="aae041" />
				<odin:gridDataCol name="aae042" isLast="true" />
	   </odin:gridJsonDataModel>                 
		<odin:gridColumnModel>
          <odin:gridRowNumColumn />
                <odin:gridColumn header="选择"  width="30" dataIndex="check" editor="checkbox" edited="true"/>
				<odin:gridColumn id="yes" header="社保编码" width="100"
					dataIndex="eac001" editor="text" edited="false" />
				<odin:gridColumn header="人员ID" width="100" hidden="true"
					dataIndex="aac001" />
				<odin:gridColumn header="姓名" width="100" dataIndex="aac003" 
				      edited="false" editor="text" />
				<odin:gridColumn header="身份证" width="100" dataIndex="aae135"
					 editor="text"  edited="false"/>
				<odin:gridColumn header="险种" width="100" dataIndex="aae140"
					 editor="select" codeType="AAE140"  edited="false"/>
				<odin:gridColumn header="补划基数" width="100" dataIndex="aae180"
					edited="true" editor="text" />
				<odin:gridColumn header="开始时间" width="100" edited="true"
					dataIndex="aae041" editor="text"/>
				<odin:gridColumn header="结束时间" width="100" edited="true"
					dataIndex="aae042" editor="text" isLast="true" />
			</odin:gridColumnModel>
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

