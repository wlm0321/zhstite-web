<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员信息变更审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveToNetStub.js"></script>
<script type="text/javascript" src="NetPersonVerify.js"></script>
<script type="text/javascript" src="getPersonAlterInfoStub.js"></script>


</head>
<body>
<odin:base>
		
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar  text="清空" handler="clear" />
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/netdeclare/netdeclareverify/OnSaveAction.do?method=onSave" method="post">
	
	<table>
		<tr>
			<td height="30" >&nbsp;</td>
		</tr>
	</table>
	<odin:groupBox title="网上申报查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
		        <tr>
		        	<odin:hidden property="falg"/>
				    <odin:dateEdit  property="cae005" label="操作时间" />
				    <td> <odin:button text="查询"  handler="getComAlterInfos"/></td>
		        </tr>
			</table>
		</odin:groupBox>

		<odin:editgrid property="grid1" autoFill="false" title="待审核列表"
		      width="785" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		 	 <odin:gridDataCol name="cae001" />
		  	<odin:gridDataCol name="cae003"/>
		  	<odin:gridDataCol name="cae0005"/>
		  	<odin:gridDataCol name="aac003"/>
		  	<odin:gridDataCol name="aae005"/>
		  	<odin:gridDataCol name="aae006"/>
		  	<odin:gridDataCol name="aac001"/>
		  	<odin:gridDataCol name="aae007" />
		  	<odin:gridDataCol name="aae008" />
		  	<odin:gridDataCol name="aae009" />
		  	<odin:gridDataCol name="cae009" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" width="70" hidden="true"/>
			<odin:gridColumn  header="操作人" dataIndex="cae003" width="80"/>
		  	<odin:gridColumn  header="操作时间" dataIndex="cae0005" width="100" />
		  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="60" />
		  	<odin:gridColumn  header="电话" dataIndex="aae005"  width="100"/>
		  	<odin:gridColumn  header="地址" dataIndex="aae006"  width="180"/>
		  	<odin:gridColumn  dataIndex="aac001" hidden="true" />
		  	<odin:gridColumn  header="邮编" dataIndex="aae007"  width="80" />
		  	<odin:gridColumn  header="户籍地址" dataIndex="aae008"  width="80" />
		  	<odin:gridColumn  header="手机号码" dataIndex="aae009"  width="80" />
		  	<odin:gridColumn  header="备注" width="140" dataIndex="cae009" edited="true" editor="text" isLast="true"/>
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		
	</odin:form>
<script>
	Ext.onReady(function(){
	 var cae005 = "";
	 getPersonAlterInfo(cae005,getPersonAlterInfoSucc,null);
	});
</script>
</odin:base>
</body>
</html>


