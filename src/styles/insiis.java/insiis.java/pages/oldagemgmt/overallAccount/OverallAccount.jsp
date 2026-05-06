<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>统筹基数账户维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OverallAccount.js"></script>
<script type="text/javascript" src="findByIdStub.js"></script>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="保存(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
        </table>	
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/overallAccount/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<odin:hidden property="aaz00001"/>
		<odin:hidden property="aaz0001"/> 
		<odin:hidden property="aac001"/> 
		<odin:hidden property="falg"/>
		<odin:hidden property="delFalg"/>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
		<odin:hidden property="auflag" />
	</tr>
</table>		
	<table>
	
	</table>
		
		
		<div id="div_grid1"></div>
		<odin:toolBar property="myToolBar">
		  <odin:separator />
		  <odin:buttonForToolBar text="增加" iconCls="remove"    cls="x-btn-text-icon"  tooltip="增加" handler="doAdd"></odin:buttonForToolBar>
		  <odin:separator />
		  <odin:buttonForToolBar text="删除" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="删除" handler="doRemoveAll"></odin:buttonForToolBar>
		</odin:toolBar>  
		 
		<odin:gridSelectColJs name="aae140" codeType="AAE140"/>
		<odin:editgrid property="grid1" title="查询信息" width="784" height="450" forceNoScroll="false"
			autoFill="false" applyTo="div_grid1" topBarId="myToolBar" afteredit="afterChange">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aaz129" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="aae001" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aic080" />
				<odin:gridDataCol name="aic079" />
				
				<odin:gridDataCol name="aic020" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="40" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
				<odin:gridColumn  header="id" width="80" dataIndex="aaz129" hidden="true"/>
				<odin:gridColumn  header="单位编码" width="80" dataIndex="aab001" edited="true" editor="text"/>
				<odin:gridColumn  header="单位名称" width="180" dataIndex="aab004" />
				<odin:gridColumn  header="缴费年度" width="80" dataIndex="aae001" edited="true" editor="number"/>
				<odin:gridColumn  header="人员ID" width="80" dataIndex="aac001"  hidden="true"/>
				<odin:gridColumn  header="组织ID" width="80" dataIndex="aaz001"  hidden="true"/>
				<odin:gridColumn  header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select" hidden="true"/>
				<odin:gridColumn  header="年度工资总额" width="100" dataIndex="aic080" edited="true" editor="number" />
				<odin:gridColumn  header="缴费月数" width="80" dataIndex="aic079" edited="true" editor="number" />
				<odin:gridColumn  header="人员缴费基数" width="100" dataIndex="aic020" edited="true" editor="number" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>
		<div id="div_grid2" style="display: none">
		</div>
		<odin:gridSelectColJs name="aae1401" codeType="AAE140"/>
		<odin:editgrid property="grid2" title="查询信息" width="784" height="450" forceNoScroll="false"
			autoFill="false" applyTo="div_grid2" >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aaz129" />
				<odin:gridDataCol name="aae001" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aic079" />
				<odin:gridDataCol name="aic080" />
				<odin:gridDataCol name="aic020" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="40" dataIndex="check" gridName="grid2" editor="checkbox" edited="true" />
				<odin:gridColumn  header="id" width="80" dataIndex="aaz129" hidden="true"/>
				<odin:gridColumn  header="缴费年度" width="80" dataIndex="aae001" edited="true" editor="number"/>
				<odin:gridColumn  header="人员ID" width="80" dataIndex="aac001"  hidden="true"/>
				<odin:gridColumn  header="组织ID" width="80" dataIndex="aaz001"  hidden="true"/>
				<odin:gridColumn  header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select"/>
				<odin:gridColumn  header="缴费月数" width="80" dataIndex="aic079" edited="true" editor="number"/>
				<odin:gridColumn  header="上年省平均工资" width="100" dataIndex="aic080" edited="true" editor="number" />
				<odin:gridColumn  header="人员缴费基数" width="100" dataIndex="aic020" edited="true" editor="number" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>
		
		</odin:form>
		<script>
			Ext.onReady(function(){	
				
			});
		</script>
</odin:base>
</body>
</html>



