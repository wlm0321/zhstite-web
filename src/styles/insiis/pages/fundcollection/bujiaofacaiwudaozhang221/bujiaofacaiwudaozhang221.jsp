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
<script type="text/javascript" src="bujiaofacaiwudaozhang221.js"></script>

<script defer="defer" language="javascript"> 

</script>
<style >

</style>
</head>
<body>

<odin:base>  

	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	<odin:form action="/com/insigma/siis/local/module/fundcollection/bujiaofacaiwudaozhang/SaveAction.do?method=save" method="post">
	<odin:hidden property="aac001"/>
	<odin:hidden property="aae135"/>
	<odin:hidden property="eac001"/>
	<odin:hidden property="rizhi"/>
	<odin:hidden property="savedata"/>
	</odin:form>
 	<odin:groupBox title="查询条件">
 	<table>
 		<tr>
		 	<odin:dateEdit property="begin" label="开始时间" format="Ymd"></odin:dateEdit>
		 	<odin:dateEdit property="end" label="结束时间" format="Ymd"></odin:dateEdit>
	 	</tr>
	 </table>
 	</odin:groupBox>
	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		 		<odin:buttonForToolBar text="查询" handler="setgrid"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>	 
	<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
	<odin:gridWithPagingTool  property="grid1" title="当前账户" height="450" width="799" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topToolBar="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="ezd003" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae009" />
			<odin:gridDataCol name="aae010" />
			<odin:gridDataCol name="ybje" />
			<odin:gridDataCol name="ead001" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="" width="100" dataIndex="aac001"  hidden="true"/>	
			<odin:gridColumn header="社保账号" width="100" dataIndex="eac001" edited="false" />		
			<odin:gridColumn header="身份证" width="100" dataIndex="aae135"  edited="false" />
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"  edited="false" />
			<odin:gridColumn header="总金额(负数)" width="100" dataIndex="ezd003"  edited="false" />
			<odin:gridColumn header="单位名称" width="100" dataIndex="aab004"  edited="false" />
			<odin:gridColumn header="银行" width="100" dataIndex="aae008" editor="select" edited="false" codeType="AAE008" />
			<odin:gridColumn header="银行账户名称" width="100" dataIndex="aae009"  edited="false" />
			<odin:gridColumn header="银行卡号" width="100" dataIndex="aae010" edited="false" />
			<odin:gridColumn header="医保金额" width="100" dataIndex="ybje"  edited="false" />			
			<odin:gridColumn header="总金额" width="100" dataIndex="ead001"  edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>
	</odin:gridWithPagingTool>
	 
</odin:base>
</body>
</html>



