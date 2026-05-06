<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<title>老数据问题处理</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="OldDataProblem.js"></script>
<script type="text/javascript" src="getAc43DetailInfoStub.js"></script>
<script type="text/javascript" src="getOldAc43DetailInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>	
<odin:form action="/com/insigma/siis/local/module/fundcollection/olddataproblem/SaveAction.do?method=save" method="post">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  isLast="true" text="保存"  handler="save"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared="" />
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<div id="div_grid1"></div>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>   
        <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>

		<odin:editgrid property="ac43" title="缴费明细" width="784" height="400"
			autoFill="true" forceNoScroll="false" applyTo="div_grid1" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aae003"/>
				<odin:gridDataCol name="aaz223"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aae078"/>
				<odin:gridDataCol name="aae180"/>
				<odin:gridDataCol name="aae020"/>
				<odin:gridDataCol name="aae022"/>
				<odin:gridDataCol name="aae058" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="50" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn header="人员ID" width="200" dataIndex="aac001"
					hidden="true"/>
				<odin:gridColumn header="人员应征明细ID" width="200" dataIndex="aaz223"
					hidden="true"/>
				<odin:gridColumn  header="险种类型" width="80"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn  header="对应费款所属期" width="100"
					dataIndex="aae003"  edited="false" />
				<odin:gridColumn  header="到帐标志" width="80"
					dataIndex="aae078" codeType="AAE078" editor="select"  edited="false" />
				<odin:gridColumn  header="缴费基数" width="100"
					dataIndex="aae180"  edited="false" />
				<odin:gridColumn  header="单位应缴" width="100"
					dataIndex="aae020"  edited="false" />
				<odin:gridColumn  header="个人应缴" width="100"
					dataIndex="aae022"  edited="false" />
				<odin:gridColumn  header="总金额" width="100"
					dataIndex="aae058"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
<div id="test3">
<table>
	<tr>
		<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="选中:" value="0" readonly="true" size="25" />
		<td width="100"></td>
		<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="25" />
	</tr>
</table>
</div>	
		</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

