<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>慢性病维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ChronicDiseaseQuerySave.js"></script>
<script type="text/javascript" src="queryHistoryStub.js"></script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="add" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
	<odin:hidden property="aac001"/>
	<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
	<odin:gridSelectColJs name="eka010" codeType="EKA010"></odin:gridSelectColJs>
	<odin:grid autoFill="false" property="grid1" width="790" height="300"
		title="登记明细信息" rowDbClick="doDbClick" collapsible="false"
		isFirstLoadData="false">
		<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="fymx" />
			<odin:gridDataCol name="aaz267" />
			<odin:gridDataCol name="aka121" />
			<odin:gridDataCol name="aka120" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" />
			<odin:gridDataCol name="aaz107" />
			<odin:gridDataCol name="aae044" />
			<odin:gridDataCol name="ake024" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="gah001" />
			<odin:gridDataCol name="eka010" />
			<odin:gridDataCol name="aae013" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="费用明细" dataIndex="fymx" edited="false" renderer="costList"
				width="60" />
			<odin:gridColumn header="申请单编号" dataIndex="aaz267" edited="false"
				width="80" />
			<odin:gridColumn header="疾病名称" dataIndex="aka121" edited="false"
				width="140" />
			<odin:gridColumn header="疾病编码" dataIndex="aka120" width="60" />
			<odin:gridColumn header="开始时间" dataIndex="aae030" width="80" />
			<odin:gridColumn header="结束时间" dataIndex="aae031" width="80" />
			<odin:gridColumn header="备案医院编码" dataIndex="aaz107" width="80" />
			<odin:gridColumn header="备案医院名称" dataIndex="aae044" width="100" />
			<odin:gridColumn header="临床诊断" dataIndex="ake024" width="100" />
			<odin:gridColumn header="申请医生姓名" dataIndex="aac003" width="80" />
			<odin:gridColumn  header="疾病国家编码" dataIndex="gah001" width="100"/>
			<odin:gridColumn header="登记类型" dataIndex="eka010" editor="select"
				codeType="EKA010" width="60" />
			<odin:gridColumn header="备注" dataIndex="aae013" width="100"
				isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
	</odin:grid>

</odin:base>
<script>
	Ext.onReady(function(){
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
<tags:SysParam />

