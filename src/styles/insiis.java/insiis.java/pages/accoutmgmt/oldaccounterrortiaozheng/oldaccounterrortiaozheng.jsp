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
<script type="text/javascript" src="oldaccounterrortiaozheng.js"></script>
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
		<odin:buttonForToolBar text="查询" handler="getAc43"/>	
		<odin:fill />	
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		
		
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	
	<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldaccounterrortiaozheng/SaveAction.do?method=save" method="post">
	<odin:hidden property="aac001"/>
	<odin:hidden property="aae135"/>
	<odin:hidden property="eac001"/>
	<odin:hidden property="aac003"/>
	<odin:hidden property="saveData"/>
	
	</odin:form>

	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		 		<odin:buttonForToolBar text="增加一行" handler="addrow"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>	 
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="bjhsnm" codeType="BJHSNM"></odin:gridSelectColJs>
	<odin:editgrid  property="grid1" title="当前账户" height="450" width="799" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz223" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aae003" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="bjhsnm" />
			<odin:gridDataCol name="aae079" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="aaz233" width="100" dataIndex="aaz223"  edited="false" hidden="true"/>	
			<odin:gridColumn header="aac001" width="100" dataIndex="aac001"  edited="false" hidden="true"/>	
			<odin:gridColumn header="险种" width="80" dataIndex="aae140" editor="select" edited="false" codeType="AAE140" />		
			<odin:gridColumn header="业务期" width="80" dataIndex="aae003"  edited="ture" editor="number" />
			<odin:gridColumn header="单位应缴" width="80" dataIndex="aae020"  edited="ture" editor="number" />
			<odin:gridColumn header="单位划账" width="80" dataIndex="aae021"  edited="ture" editor="number" />
			<odin:gridColumn header="个人应缴" width="80" dataIndex="aae022"  edited="ture" editor="number" />			
			<odin:gridColumn header="个人划账" width="80" dataIndex="aae023" edited="ture" editor="number"/>
			<odin:gridColumn header="本金或上年末" width="80" dataIndex="bjhsnm" editor="select" edited="true" codeType="BJHSNM"/>
			<odin:gridColumn header="到账时间" width="80" dataIndex="aae079"  edited="ture" editor="date" format="Ymd" isLast="true" />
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



