<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员险种增加申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveToNetStub.js"></script>
<script type="text/javascript" src="NetAddRegVerify.js"></script>
<script type="text/javascript" src="getAddRegInfoStub.js"></script>
</head>
<body>
<odin:base>
	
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
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<odin:form action="/com/insigma/siis/local/module/netdeclare/netaddregverify/SaveAction.do?method=save" method="post">
	<table>
		<tr>
			<td height="2" >&nbsp;</td>
		</tr>
	</table>
		<odin:groupBox title="网上申报查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				
		        <tr>
		        	<odin:hidden property="falg"/>
				    <odin:dateEdit  property="cae005" label="操作时间" />
				    <td> <odin:button text="查询"  handler="getInfo"/></td>
		        </tr>
			</table>
		</odin:groupBox>
		 
		 <odin:editgrid property="grid1" autoFill="false" title="待审核列表" rowDbClick="doDbClick"
		      width="780" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		 	 <odin:gridDataCol name="cae001" />
		  	<odin:gridDataCol name="cae003"/>
		  	<odin:gridDataCol name="cae0005"/>
		  	<odin:gridDataCol name="aac001"/>
		  	<odin:gridDataCol name="eac001"/>
		  	<odin:gridDataCol name="aac002" />
		  	<odin:gridDataCol name="aac003"/>
		  	<odin:gridDataCol name="aab001"/>
		  	<odin:gridDataCol name="aae160"/>
		  	<odin:gridDataCol name="aae035"/>
		  	<odin:gridDataCol name="aac039"/>
		  	<odin:gridDataCol name="cae009" isLast="true"/>
		  	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" width="60" hidden="true"/>
			<odin:gridColumn  header="操作人" dataIndex="cae003" width="70"/>
		  	<odin:gridColumn  header="操作时间" dataIndex="cae0005" width="80" />
		  	<odin:gridColumn   dataIndex="aac001"  hidden="true"/>
		  	<odin:gridColumn  header="人员编码" dataIndex="eac001"  width="80"/>
		  	<odin:gridColumn  header="身份证" dataIndex="aac002"  width="140" />
		  	<odin:gridColumn   header="姓名" dataIndex="aac003" width="60"/>
		  	<odin:gridColumn   dataIndex="aab001" width="100" hidden="true"/>
		  	<odin:gridColumn   header="变更原因" dataIndex="aae160" width="100"/>
		  	<odin:gridColumn   header="变更时间" dataIndex="aae035" width="80" />
		  	<odin:gridColumn   header="缴费基数" dataIndex="aac039" width="60"/>
		  	<odin:gridColumn  header="备注" width="140" dataIndex="cae009" edited="true" editor="text" isLast="true"/>
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		
	</odin:form>
<script>
	Ext.onReady(function(){
	  var aac001="";
	  var cae005="";
	  getAddRegInfo(aac001,cae005,getAddRegInfoSucc,null);
	});
</script>
</odin:base>
</body>
</html>


