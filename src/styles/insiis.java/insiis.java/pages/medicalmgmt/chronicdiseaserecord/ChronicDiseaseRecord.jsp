<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>慢性病备案</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ChronicDiseaseRecord.js"></script>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:separator></odin:separator>
	<odin:buttonForToolBar  text="新增(<U>A</U>)" handler="add" />
	<odin:separator></odin:separator>
	<odin:buttonForToolBar  text="修改(<U>U</U>)" handler="update" />
	<odin:separator></odin:separator>
	<odin:buttonForToolBar isLast="true"  text="删除(<U>S</U>)" handler="del" />
</odin:toolBar>
<br/>
<br/>
	<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
	<odin:hidden property="aae005" />
	<odin:hidden property="aac001" />
	<odin:hidden property="aac003" />
	<odin:hidden property="eka003" />
	<odin:hidden property="aka121" />
	<odin:hidden property="flag" />
	<odin:hidden property="flag1" />
	<odin:hidden property="eka010" />
	<odin:hidden property="ekz001" />
	<odin:hidden property="akc021" />
	<odin:groupBox title="登记信息">
		<table border="0" id="myform" align="center" width="98%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aaz267" label="申请单编号" size="20"
					readonly="true" />
				<odin:select property="aka121" label="疾病名称" codeType="aka035_ch"
					readonly="true" size="20" editor="false" />
				<odin:textEdit property="aka120" label="疾病编码" size="20"
					readonly="true" />
			</tr>
			<tr>
				<odin:dateEdit property="aae030" label="开始时间" readonly="true"
					size="20" />
				<odin:dateEdit property="aae031" label="结束时间" readonly="true"
					size="20" />
				<odin:textEdit property="aac003s" label="申请医生姓名" readonly="true"
					size="20" />
			</tr>
			<tr>
				<odin:select colspan="4" property="aae044" hideTrigger="true"
					displayField="value" size="70" minChars="2" onchange="getInfo"
					url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
					editor="true" tpl="odin.showValueAndFilterCodeFtl" label="主要就诊医院1">
				</odin:select>
				<odin:textEdit colspan="2" property="aaz107" size="28"
					readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit colspan="6" property="ake024" label="临床诊断"
					readonly="true" size="100" />
			</tr>
			<tr>
				<odin:textEdit colspan="6" property="aae013" label="备注" size="100" />
			</tr>
		</table>
	</odin:groupBox>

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
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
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

