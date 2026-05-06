<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>村组编码录入</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="LandtransVillageInput.js"></script>
<script type="text/javascript" src="loadTownInfoStub.js"></script>
<script type="text/javascript" src="loadVillageInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtransvillageinput/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table width="100%">
	<tr>
		<td width="300" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
		<td align="left" valign="top">
			<div id="grid2"></div>
			<odin:groupBox>
				<table>
					<odin:textEdit property="aaa103" label="村组名称" width="200"></odin:textEdit>
					<odin:hidden property="aaa105" />
				</table>
			</odin:groupBox>
		</td>
	</tr>
</table>
</odin:form>	
<odin:hidden property="deleteList"/>

<odin:editgrid property="list1" applyTo="grid1" title="镇(街道)信息" width="300" height="410" rowDbClick="loadVillage" sm="row">
	<odin:gridDataModel>
		<odin:gridDataCol name="aaa102" />
		<odin:gridDataCol name="aaa103" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn/>	
		<odin:gridColumn  header="镇(街道)编码" dataIndex="aaa102" width="50" edited="false"/>  
		<odin:gridColumn  header="镇(街道)名称" dataIndex="aaa103" width="50" edited="false" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{data:[]}
	</odin:gridJsonData>	
</odin:editgrid>

<odin:editgrid property="list2" applyTo="grid2" title="村组信息" width="480"  height="410" sm="row">
	<odin:gridDataModel>
				<odin:gridDataCol name="aaa100" />
				<odin:gridDataCol name="aaa102" />
				<odin:gridDataCol name="aaa103" />
				<odin:gridDataCol name="aaa105" />
				<odin:gridDataCol name="aae100" />
				<odin:gridDataCol name="aaa104" />
				<odin:gridDataCol name="aaz093" type="int"/>
				<odin:gridDataCol name="flag" type="int" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="代码类别" dataIndex="aaa100" width="35" edited="false" hidden="true"/>  
				<odin:gridColumn  header="村组编码" dataIndex="aaa102" width="30" editor="text" />
				<odin:gridColumn  header="村组名称" dataIndex="aaa103" width="70" editor="text" />
				<odin:gridColumn  header="参数分类" dataIndex="aaa105" width="35" edited="false" hidden="true" />
				<odin:gridColumn  header="有效标志位" dataIndex="aae100" width="40" edited="false" hidden="true" />
				<odin:gridColumn  hidden="true" header="维护标志" dataIndex="aaa104" width="35" edited="false" />
				<odin:gridColumn  hidden="true" header="代码ID" dataIndex="aaz093" width="35" />
				<odin:gridColumn  hidden="true" header="标志位" dataIndex="flag" width="35" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
			{data:[]}
	</odin:gridJsonData>		
</odin:editgrid>

</odin:base>
</body>
</html>

