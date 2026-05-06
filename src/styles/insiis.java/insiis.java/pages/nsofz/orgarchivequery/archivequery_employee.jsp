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
</head>
<body>
<odin:base>

	<table width="100%">
		<tr>
			<odin:select property="aae140" label="险种信息" codeType="AAE140" ></odin:select>
			<odin:select property="aac031" label="人员缴费状态" codeType="AAC031" value="1"></odin:select>
			<td><odin:button handler="searchPerInfo" text="查询"></odin:button></td>
		</tr>
	</table>

    <odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
    
    
	<odin:toolBar property="myToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	   <odin:buttonForToolBar text="打印在职职工花名册(所有险种)" handler="billPrintAllData" ></odin:buttonForToolBar>  
	   <odin:buttonForToolBar text="打印在职职工花名册(单险种)" handler="billPrintData" isLast="true"></odin:buttonForToolBar>  
	  </odin:toolBar>
    <odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="在职职工信息" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
	width="780" height="450" pageSize="50" url="/com/insigma/siis/local/module/organizationmgmt/archivequery/GetPersonInfoAction.do?method=getPersonInfo">
	   <odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
	        <odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007"/>
			<odin:gridDataCol name="aae041"/>
			<odin:gridDataCol name="aac008"/>
			<odin:gridDataCol name="aac031"/>
			<odin:gridDataCol name="aae180" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn id="yes" header="社保编号" width="80"
				dataIndex="eac001" edited="false" />
			<odin:gridColumn header="险种类型" width="100" dataIndex="aae140" codeType="AAE140"
				edited="false" editor="select"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135" renderer="changeToUrl"
				edited="false"/>
			<odin:gridColumn header="参加工作时间" width="100" dataIndex="aac007"
				edited="false"/>
			<odin:gridColumn header="参保时间" width="100" dataIndex="aae041"
				edited="false"/>
			<odin:gridColumn header="参保状态" width="100" dataIndex="aac008"
				editor="select" codeType="AAC008" edited="false"/>
			<odin:gridColumn header="缴费状态" width="100" dataIndex="aac031"
				editor="select" codeType="AAC031" edited="false"/>				
			<odin:gridColumn header="缴费基数" width="100" dataIndex="aae180"
				edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:base>
<odin:hidden property="aaz001" value='<%= request.getParameter("aaz001")%>'/>
<script>
	Ext.onReady(function(){
	    var aaz001='<%= request.getParameter("aaz001")%>';
	    if(aaz001!=""){
           getInsureType(aaz001,getInsureSuccess,null);
	    }
	});

</script>
</body>
</html>

