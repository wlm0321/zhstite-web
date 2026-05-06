<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>出国带药</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="takemedicneabroadrecord.js"></script>
<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/task/taskzw20/getprojidStub.js"></script>
<body>
<odin:base>
	<br />
	<br />
	<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo"
			iconCls="iconToolBarBtnPrint" />
		<odin:separator />
		<odin:buttonForToolBar text="新增" handler="doSave"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar text="更新" handler="update"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar text="删除" handler="deleteinfo"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="" isLast="true" />
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/takemedicneabroadrecord/DoSaveAction.do?method=doSave"
		method="post">


		<odin:groupBox title="出国带药登记">
			<table border="0" id="myform" align="center" width="98%"
				cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<odin:dateEdit property="aae030" required="true" label="备案开始时间"
						onkeydown="doTab(this)" colspan="2" onblur="doTime(this)"
						size="23" />
					<odin:dateEdit property="aae031" label="备案结束时间"
						onkeydown="doTab(this)" colspan="5" onblur="doAae031(this)"
						size="23" />
					<odin:hidden property="aaz308" />
					<odin:hidden property="aaz267" />
					<odin:hidden property="aac001" />
					<odin:hidden property="flag" />
					<odin:hidden property="aac003" />
					<odin:hidden property="aae135" />
					<odin:hidden property="eac001" />
					<odin:hidden property="projid" />
				</tr>
				<odin:textEdit property="aae335" label="护照编号" />
				<odin:textEdit property="aae336" label="前往地点" />
				<tr>
					<odin:textEdit colspan="7" property="aae013" label="备注" size="82" />
				</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="登记信息">
			<table border="0" id="myform3" align="center" width="98%"
				cellpadding="0" cellspacing="0">
				<tr>
					<odin:numberEdit property="eac101" label="医保联系手机" size="30" />
					<odin:textEdit property="aae0142" label="医保其他联系电话" size="40" />
				</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="其他部门共享信息">
			<table border="0" id="myform2" align="center" width="98%"
				cellpadding="0" cellspacing="0">
				<tr>
					<odin:textEdit property="tel" label="绑定手机" size="30"
						readonly="true" />
					<odin:textEdit property="aae005dy" label="养老待遇联系电话" size="40"
						readonly="true" />
				</tr>
			</table>
		</odin:groupBox>
	</odin:form>
	<odin:editgrid property="grid1" title="申请明细信息" rowDbClick="doDbClick"
		pageSize="500" autoFill="false"
		url="/common/pageQueryAction.do?method=query" width="785" height="300"
		isFirstLoadData="true" forceNoScroll="false" rowDbClick="doDbClick">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aaz267" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" />
			<odin:gridDataCol name="aae335" />
			<odin:gridDataCol name="aae336" />
			<odin:gridDataCol name="aae013" />
			<odin:gridDataCol name="aae100" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="事件ID" hidden="true" dataIndex="aaz308"
				width="100" />
			<odin:gridColumn header="人员ID" hidden="true" dataIndex="aac001"
				width="100" />
			<odin:gridColumn header="ID" hidden="true" dataIndex="aaz267"
				width="100" />
			<odin:gridColumn header="备案开始时间" dataIndex="aae030" width="160" />
			<odin:gridColumn header="备案结束时间" dataIndex="aae031" width="160" />
			<odin:gridColumn header="护照编号" dataIndex="aae335" width="160" />
			<odin:gridColumn header="前往地点" dataIndex="aae336" width="160" />
			<odin:gridColumn header="备注" dataIndex="aae013" width="160" />
			<odin:gridColumn header="有效标志" dataIndex="aae100" width="160"
				isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
<script>
Ext.onReady(function(){ 
	   
	    document.all.aac001.value='<%=request.getParameter("aac001")%>'; 
	    document.all.projid.value='<%=request.getParameter("projid")%>'; 
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    } 
	});

 
</script>
</body>
</html>

