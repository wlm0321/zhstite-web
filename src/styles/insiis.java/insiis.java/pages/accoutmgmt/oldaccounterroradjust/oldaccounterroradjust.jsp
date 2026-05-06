<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工资档案明细修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="oldaccounterroradjust.js"></script>
<script defer="defer" language="javascript"> 

</script>

</head>
<body>

<odin:base>  

	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">

		<odin:textForToolBar text="业务输入区" />		
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:fill />
		<odin:buttonForToolBar text="查询" handler="getIc02"/>	
		<odin:fill />	
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		
		
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	
	<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldaccounterroradjust/SaveAction.do?method=save" method="post">
	<odin:hidden property="aac001"/>
	<odin:hidden property="aae135"/>
	<odin:hidden property="eac001"/>
	<odin:hidden property="aac003"/>
	<odin:hidden property="saveData"/>
	
	</odin:form>

	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		 		<odin:buttonForToolBar text="保存" handler="save"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>	 
	<odin:gridSelectColJs name="aaa119" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac040" codeType="EAC040"></odin:gridSelectColJs>
	<odin:editgrid  property="grid1" title="当前账户" height="450" width="799" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz117" />
			<odin:gridDataCol name="aaa119" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aae001" />
			<odin:gridDataCol name="aic079" />
			<odin:gridDataCol name="aic042" />
			<odin:gridDataCol name="eac040" />
			<odin:gridDataCol name="eac039" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="aaz117" width="100" dataIndex="aaz117"  edited="false" hidden="true"/>	
			<odin:gridColumn header="险种" width="100" dataIndex="aaa119" editor="select" edited="false" codeType="AAE140" />		
			<odin:gridColumn header="aac001" width="100" dataIndex="aac001"  edited="false" hidden="true"/>
			<odin:gridColumn header="aaz159" width="100" dataIndex="aaz159"  edited="false" hidden="true"/>
			<odin:gridColumn header="年度" width="100" dataIndex="aae001"  edited="false" />
			<odin:gridColumn header="月数" width="100" dataIndex="aic079"  edited="false" />
			<odin:gridColumn header="累计月数" width="100" dataIndex="aic042"  edited="false" />			
			<odin:gridColumn header="结息类型" width="100" dataIndex="eac040" editor="select" edited="true" codeType="EAC040"/>
			<odin:gridColumn header="结息时间" width="100" dataIndex="eac039"  edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	
</odin:base>
</body>
</html>



