<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="weidaozhanghexiao.js"></script>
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
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>
	
	<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
	<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/weidaozhanghexiao/SaveAction.do?method=save" method="post">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	                <odin:hidden property="aac001"/>  
	                <odin:hidden property="eac001"/> 
	                <odin:hidden property="aac003"/>  
	                <odin:hidden property="aae135"/>  				                
					<odin:hidden property="saveData"/>
	 </table>
         
	
	
	</odin:form>
	
	<odin:editgrid  property="grid1" title="人员列表" height="450" width="900" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="sblsh" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae003" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="gryjje" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />     
				<odin:gridColumn header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>	
				<odin:gridColumn header="社保流水号" width="120" dataIndex="sblsh"   edited="false"/>
				<odin:gridColumn header="姓名" width="120" dataIndex="aac003"  edited="false" />
				<odin:gridColumn header="对应费款所属期" width="120" dataIndex="aae003"  edited="false" />
				<odin:gridColumn header="单位名称" width="200" dataIndex="aab004"  edited="false" />
				<odin:gridColumn header="个人应缴金额" width="80" dataIndex="gryjje"  isLast="true"  edited="false"/>		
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



