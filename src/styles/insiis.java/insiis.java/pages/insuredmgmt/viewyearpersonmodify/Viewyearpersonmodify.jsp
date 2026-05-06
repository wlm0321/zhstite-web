<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员视同年限修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Viewyearpersonmodify.js"></script>
<script type="text/javascript" src="findByIdStub.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/viewyearpersonmodify/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="eac0001"/>
		<odin:hidden property="aac0003"/>
		<odin:hidden property="aae0135"/>
	</tr>
</table>		

		<table>
		 <tr>
		    <td><odin:select property="aae1400" label="险种" codeType="AAE140" value="10"/><td>
		    <td><odin:button handler="search" text="按险种查询"/></td>
		 </tr>
		</table>
		
		<div id="div_grid"></div>
		<odin:gridSelectColJs name="aae14000" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
		<odin:editgrid property="grid1"  title="查询信息" width="784" height="360" forceNoScroll="false" afteredit="afterChange"
			autoFill="false" applyTo="div_grid" >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aaz159" />
				<odin:gridDataCol name="aae14000" />
				<odin:gridDataCol name="aae030" />
				<odin:gridDataCol name="aic0001" />
				<odin:gridDataCol name="aic0002" />
				<odin:gridDataCol name="aac033" />
				<odin:gridDataCol name="aae026" />
				<odin:gridDataCol name="eac070" />
				<odin:gridDataCol name="aac008" />
				<odin:gridDataCol name="aab050" />
				<odin:gridDataCol name="eac115" />
				<odin:gridDataCol name="aae035" />
				<odin:gridDataCol name="aae160" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
				<odin:gridColumn  header="id" width="60" dataIndex="aaz159" hidden="true"/>
				<odin:gridColumn  header="险种类型" width="60" dataIndex="aae14000" codeType="AAE140" editor="select" hidden="true"/>
				<odin:gridColumn  header="开始日期" width="70" dataIndex="aae030" />
				<odin:gridColumn  header="视同缴费累计年数" width="105" dataIndex="aic0001" edited="true" editor="number"/>
				<odin:gridColumn  header="视同缴费累计月数" width="105" dataIndex="aic0002" edited="true" editor="number"/>
				<odin:gridColumn  header="首次参保日期" width="90" dataIndex="aac033" />
				<odin:gridColumn  header="账户建立年月" width="90" dataIndex="aae026" />
				<odin:gridColumn  header="享受待遇状态" width="90" dataIndex="eac070" codeType="EAC070" editor="select"/>
				<odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select"/>
				<odin:gridColumn  header="参保日期" width="80" dataIndex="aab050" />
				<odin:gridColumn  header="首次到账时间" width="90" dataIndex="eac115" />
				<odin:gridColumn  header="变更日期" width="80" dataIndex="aae035" edited="true" editor="number"/>
				<odin:gridColumn  header="变更原因" width="90" dataIndex="aae160" edited="true" editor="number" isLast="true"/>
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
<tags:SysParam/>


