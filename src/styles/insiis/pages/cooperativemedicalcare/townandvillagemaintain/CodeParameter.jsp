<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>镇村维护</title>
<odin:head/>

<script type="text/javascript" src="CodeParameter.js"></script>
<script type="text/javascript" src="addParameterStub.js"></script>
<script type="text/javascript" src="deleteParameterStub.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="loadParameterMessageStub.js"></script>


<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/townandvillagemaintain/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="100%">
	<tr>
		<td width="300" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
		<td align="left" valign="top">
			<div id="grid2"></div>
		</td>
	</tr>
	<tr>
		<td width="300" align="left" valign="top">
			
		</td>			
		<td align="left" valign="top">
			<div id="grid3"></div>
		</td>
	</tr>
	
<odin:hidden property="deleteList"/>
	
</table>

<odin:editgrid property="list1" topBarId="myToolBar1" applyTo="grid1" title="代码表信息" width="300" height="410" beforeedit="doReady" sm="row">
	<odin:gridDataModel>
				<odin:gridDataCol name="aaa100" />
				<odin:gridDataCol name="aaa102" />
				<odin:gridDataCol name="aaa103" isLast="true" />
	</odin:gridDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="代码类别" dataIndex="aaa100" width="30" editor="text" />  
				<odin:gridColumn  header="代码值" dataIndex="aaa102" width="30" editor="text" />
				<odin:gridColumn  header="名称" dataIndex="aaa103" width="60" editor="text" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
      		data:[]
  		}
	</odin:gridJsonData>		
</odin:editgrid>


<odin:toolBar property="myToolBar2">
			<odin:fill></odin:fill>	
			<odin:buttonForToolBar text="删除" handler="doDelete2" iconCls="iconToolBarBtnRemove"/>
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="doAdd2" iconCls="iconToolBarBtnAdd" isLast="true"/>
</odin:toolBar>

<odin:editgrid property="list2" topBarId="myToolBar2" applyTo="grid2" title="镇信息" width="480"  height="410"  afteredit="doEdit2" sm="row" rowDbClick="loadvillage" >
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
				<odin:gridColumn  header="代码类别" dataIndex="aaa100" width="35" />  
				<odin:gridColumn  header="代码值" dataIndex="aaa102" width="50" editor="text"/>
				<odin:gridColumn  header="代码名称" dataIndex="aaa103" width="70"  editor="text"/>
				<odin:gridColumn  header="参数分类" dataIndex="aaa105" width="35"  editor="text"/>
				<odin:gridColumn  header="有效标志位" dataIndex="aae100" width="40"  editor="text"/>
				<odin:gridColumn  hidden="true" header="维护标志" dataIndex="aaa104" width="35"  />
				<odin:gridColumn  hidden="true" header="代码ID" dataIndex="aaz093" width="35" />
				<odin:gridColumn  hidden="true" header="标志位" dataIndex="flag" width="35" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
			{
      			data:[]
  			}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="myToolBar3">
			<odin:fill></odin:fill>	
			<odin:buttonForToolBar text="删除" handler="doDelete3" iconCls="iconToolBarBtnRemove"/>
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="doAdd3" iconCls="iconToolBarBtnAdd" isLast="true"/>
</odin:toolBar>

<odin:editgrid property="list3" topBarId="myToolBar3" applyTo="grid3" title="村信息" width="480"  height="410"  afteredit="doEdit3" sm="row">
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
				<odin:gridColumn  header="代码类别" dataIndex="aaa100" width="35" editor="text" />  
				<odin:gridColumn  header="代码值" dataIndex="aaa102" width="60" editor="text" />
				<odin:gridColumn  header="代码名称" dataIndex="aaa103" width="60" editor="text" />
				<odin:gridColumn  header="参数分类" dataIndex="aaa105" width="60" editor="text" />
				<odin:gridColumn  header="有效标志位" dataIndex="aae100" width="40" editor="text" />
				<odin:gridColumn  hidden="true" header="维护标志" dataIndex="aaa104" width="35" editor="text" />
				<odin:gridColumn  hidden="true" header="代码ID" dataIndex="aaz093" width="35" />
				<odin:gridColumn  hidden="true" header="标志位" dataIndex="flag" width="35" isLast="true"/>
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

