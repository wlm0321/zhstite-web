<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>补充医疗保险基金结算管理</title>
<style type="text/css">
.listname {
	font-family: "黑体", "宋体";
	font-size: 10px;
	font-weight: bold;
}

.upper {
	text-transform: uppercase;
}

.lower {
	text-transform: lowercase;
}
</style>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ComplementaryMedicine.js"></script>
<script type="text/javascript" src="queryAbe7Stub.js"></script>
<script type="text/javascript" src="checkAbe7Stub.js"></script>
<script type="text/javascript" src="createAbe7InfoStub.js"></script>
<script type="text/javascript" src="getEaa023Stub.js"></script>
<script>
</script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	
		<table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
		</table>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="打印联系函(<U>P</U>)" handler="inprint" iconCls="iconToolBarBtnSave"/>
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/fundcollection/complementarymedicine/SaveAction.do?method=save" method="post">
		<odin:hidden property="rowId" /><!-- 行号 -->
	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
		   <tr>
		   		<odin:textEdit property="aae002" label="业务期" />
		   		<td>
		   		<odin:button handler="create" text="生成结算数据"></odin:button>
		   		</td>
		   		<td>
		   		<odin:button handler="query" text="查询"></odin:button>
		   		</td>
		   </tr>
	    </table>
    </odin:groupBox>
		 <table id="eee"  cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		<odin:toolBar property="myToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加(<U>N</U>)" handler="click" iconCls="iconToolBarBtnAdd" />
			<odin:separator />
			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="click1" iconCls="iconToolBarBtnRemove" isLast="true" />
		</odin:toolBar>
		<odin:gridSelectColJs name="eab014" codeType="EAB014_2" ></odin:gridSelectColJs>   
		<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar"  width="784" height="250" title="补充医疗保险基金投保资金结算表" beforeedit="getRow" >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eab014" />
				<odin:gridDataCol name="aae002" />
				<odin:gridDataCol name="aab119" />
				<odin:gridDataCol name="aic020" />
				<odin:gridDataCol name="aae058" />
				<odin:gridDataCol name="aae024" />
				<odin:gridDataCol name="aae020" />
				<odin:gridDataCol name="tad002" />
				<odin:gridDataCol name="tad003" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		  	<odin:gridColumn  header="投保人员类别"  dataIndex="eab014" codeType="EAB014_2" width="120" editor="select"/>
		  	<odin:gridColumn  header="投保结算期间"  dataIndex="aae002"  width="80" editor="text"/>
		  	<odin:gridColumn  header="投保人数"  dataIndex="aab119"  width="80" editor="text"/>
		  	<odin:gridColumn  header="投保标准"  dataIndex="aic020"  width="80" editor="text"/>
		  	<odin:gridColumn  header="应付合计"  dataIndex="aae058"  width="120" editor="text"/>
		  	<odin:gridColumn  header="其中财政资金"  dataIndex="aae024"  width="120" editor="text"/>
		  	<odin:gridColumn  header="其中医保统筹基金"  dataIndex="aae020"  width="120" editor="text" />
		  	<odin:gridColumn  header="暂扣考核款"  dataIndex="tad002"  width="120" editor="text" />
		  	<odin:gridColumn  header="实拨合计"  dataIndex="tad003"  width="120" editor="text" isLast="true"/>

		</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>
		</odin:editgrid>
</table>

	</odin:form>
<script>   
Ext.onReady(function(){
});
</script>
</odin:base>
</body>
</html>

