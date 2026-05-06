<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育预算内单位年度支付调整</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FerBudget.js"></script>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="保存(<u>S</S>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
        </table>	
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/ferbudget/SaveAction.do?method=save" method="post">

	<odin:groupBox title="查询条件">
		<table>
			<tr>
				<odin:numberEdit property="ksny" label="开始年月" maxlength="6"/>
				<odin:numberEdit property="jsny" label="结束年月" maxlength="6"/>
				<td><odin:button handler="query" text="查询"></odin:button></td>
			</tr>
		</table>	
	</odin:groupBox>
	
	<odin:groupBox title="查询信息">
	
	<div id="div_grid1"></div>
		<odin:gridWithPagingTool property="grid1" title="查询信息" width="784" height="450" forceNoScroll="false"
			applyTo="div_grid1" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="rownum"/>
				<odin:gridDataCol name="aab019" />
				<odin:gridDataCol name="rs" />				
				<odin:gridDataCol name="syjt" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="序号" width="80" dataIndex="rownum" />
				<odin:gridColumn  header="单位类型" width="80" dataIndex="aab019" edited="true" />
				<odin:gridColumn  header="人数" width="80" dataIndex="rs" />
				<odin:gridColumn  header="生育津贴" width="100" dataIndex="syjt" edited="true"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
		</odin:groupBox>
	</odin:form>
		<script>
			Ext.onReady(function(){	
				
			});
		</script>
</odin:base>
</body>
</html>



