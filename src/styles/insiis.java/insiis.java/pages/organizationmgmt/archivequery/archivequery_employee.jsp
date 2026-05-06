<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<script type="text/javascript" src="archivequery_employee.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="getInsureTypeStub.js"></script>
<script type="text/javascript" src="getAllPersonTotalInfoStub.js"></script>
<script type="text/javascript" src="SendYgzwStub.js"></script>
</head>
<body>
<odin:base>
		<table width="100%">
		<tr>
			<odin:select property="aae140" label="险种信息" codeType="AAE140" width="110"></odin:select>
			<odin:select property="ezd001" label="特殊标志" codeType="EZD001" width="110"></odin:select>
			<odin:select property="aac031" label="人员缴费状态" codeType="AAC031" value="1" width="110"></odin:select>
			<td><odin:button handler="searchPerInfo" text="查询"></odin:button></td>
		</tr>
		<tr>
			<odin:textEdit property="allperson" label="总人数" readonly="true" width="110"/>
			<odin:textEdit property="allaic020" label="总基数" readonly="true" width="110"/>
		</tr>
			<odin:textEdit property="townperson" label="城镇人数" readonly="true" width="110"/>
			<odin:textEdit property="countryperson" label="农村人数" readonly="true" width="110"/>
			<odin:textEdit property="otherperson" label="其他人数" readonly="true" width="110"/>
		<tr>
		</tr>
		</table>

    <odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
    
	<odin:toolBar property="myToolBar">
	  <odin:separator />
	   <odin:buttonForToolBar text="盘片导出" handler="exportPerson" ></odin:buttonForToolBar>  
	  <odin:fill></odin:fill>  
	  <odin:separator />
	   <odin:buttonForToolBar text="打印在职职工花名册(所有险种)" handler="billPrintAllData" ></odin:buttonForToolBar>  	   
	   <odin:buttonForToolBar text="打印在职职工参保证明" handler="billPrintOnData" ></odin:buttonForToolBar>  
	   <odin:buttonForToolBar text="打印在职职工花名册(单险种)" handler="billPrintData" isLast="true"></odin:buttonForToolBar> 
	  </odin:toolBar>
    <odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="在职职工信息" autoFill="false" grouping="true" groupCol="aae140"
    						isFirstLoadData="false"  forceNoScroll="false" width="780" height="550" pageSize="50" counting="true" sm="row"
							url="/com/insigma/siis/local/module/organizationmgmt/archivequery/GetPersonInfoAction.do?method=getPersonInfo">
	   <odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
	        <odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007" />
			<odin:gridDataCol name="aac033" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aac008" />
			<odin:gridDataCol name="aac031" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aaz289" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn id="yes" header="社保编号" width="80"
				dataIndex="eac001" edited="false"  renderer="changeToUrl"/>
			<odin:gridColumn header="姓名" width="80" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135" edited="false"/>
			<!--<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135" renderer="changeToUrl" edited="false"/>-->
			<odin:gridColumn header="参加工作时间" width="80" dataIndex="aac007"
				edited="false" hidden="true"/>
			<odin:gridColumn header="首次参保时间" width="80" dataIndex="aac033"
				edited="false" hidden="true"/>
			<odin:gridColumn header="险种类型" width="80" dataIndex="aae140" codeType="AAE140"
				edited="false" editor="select"/>
			<odin:gridColumn header="征缴费率" width="150" dataIndex="aaz289" codeType="AAZ289"
				edited="false" editor="select"/>
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001" codeType="EZD001"
				edited="false" editor="select" hidden="true"/>
			<odin:gridColumn header="参保时间" width="80" dataIndex="aab050"
				edited="false"/>			
			<odin:gridColumn header="开始缴费时间" width="80" dataIndex="aae030"
				edited="false"/>			
			<odin:gridColumn header="缴费基数" width="80" dataIndex="aic020"
				edited="false"/>
			<odin:gridColumn header="参保状态" width="80" dataIndex="aac008"
				editor="select" codeType="AAC008" edited="false"/>
			<odin:gridColumn header="缴费状态" width="80" dataIndex="aac031"
				editor="select" codeType="AAC031" edited="false" isLast="true"/>		
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
<odin:hidden property="tablename"/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="在职职工导出" id="simpleExpWin" height="160"></odin:window>

<div id="test1">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
	<odin:tabLayOut />
	<tr>
		<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="554" selectFailure="orgSearch" />
	</tr>
	</table>		 
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" title="单位信息" collapsible="true"></odin:groupBoxNew>
</odin:base>
<script>
	Ext.onReady(function(){
	 	Ext.getCmp('mygroupBox1').hide();
	    var aab001='<%= request.getParameter("aab001")%>';
	    document.all.tablename.value= '<%= request.getParameter("tablename")%>';
	    if(aab001!="null"&&aab001!=""){
		    document.all.aab001.value=aab001;
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetCorpInfoByCodeAction.do?method=getCorpInfoByCode",
							{'aab001':aab001},getCorpInfoSuccess,getCorpInfoFailure);
		}
	});

</script>
</body>
</html>

