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
<script type="text/javascript" src="SuburbiaInsure222.js"></script>
<script type="text/javascript" src="getins222InfoStub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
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
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/suburbiainsure222/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<odin:hidden property="aac001"/> 
		<odin:hidden property="aac006"/> 
	</tr>
</table>		

		
		
		<div id="div_grid1"></div>
		<odin:toolBar property="myToolBar">
		  <odin:separator />
		  <odin:buttonForToolBar text="增加" iconCls="remove"    cls="x-btn-text-icon"  tooltip="增加" handler="doAdd"></odin:buttonForToolBar>
		  <odin:separator />
		  <odin:buttonForToolBar text="删除" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="删除" handler="doRemoveAll"></odin:buttonForToolBar>
		</odin:toolBar>  
		 
		<odin:gridSelectColJs name="enc001" codeType="ENC001"/>
		<odin:editgrid property="grid" title="查询信息" width="784" height="450" forceNoScroll="false" sm="row"
			autoFill="false" applyTo="div_grid1" topBarId="myToolBar" afteredit="afterChange">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aae007" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="year" />
				<odin:gridDataCol name="enc001"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="id" width="80" dataIndex="aaz129" hidden="true"/>
				<odin:gridColumn  header="人员类型" width="160" dataIndex="enc001" codeType="ENC001" editor="select" filter=" aaa105='1'"/>
				<odin:gridColumn  header="开始年月" width="100" dataIndex="aae007" edited="true" editor="number"  />
				<odin:gridColumn  header="结束年月" width="100" dataIndex="aae008" edited="true" editor="number"  />
				<odin:gridColumn  header="总月数" width="80" dataIndex="aae009" edited="true" editor="number" />
				<odin:gridColumn  header="年月" width="80" dataIndex="year" edited="true" editor="number" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>
		
		</odin:form>
</odin:base>
</body>
</html>



