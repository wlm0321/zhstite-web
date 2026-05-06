<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位信息变更审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveToNetStub.js"></script>
<script type="text/javascript" src="getComInfoStub.js"></script>
<script type="text/javascript" src="getComInfo2Stub.js"></script>
<script type="text/javascript" src="NetComVerify.js"></script>
<script type="text/javascript" src="getComAlterInfoStub.js"></script>
<script type="text/javascript" src="getComAlterInfo2Stub.js"></script>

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
			<odin:buttonForToolBar  text="清空" handler="clear" />
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/netdeclare/netdeclareverify/SaveAction.do?method=save" method="post">
	<table>
		<tr>
			<td height="2" >&nbsp;</td>
		</tr>
	</table>
		<odin:groupBox title="网上申报查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="540" selectFailure="orgSearch" selectSuccess="getOrgInfo"/>
				</tr>
		        <tr>
		        	<odin:hidden property="falg"/>
				    <odin:dateEdit  property="cae005" label="操作时间" />
				    <td> <odin:button text="查询"  handler="getComAlterInfos"/></td>
		        </tr>
			</table>
		</odin:groupBox>
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="南湖区" handler="nanhuInfo"  ></odin:buttonForToolBar>
 			<odin:buttonForToolBar text="秀洲区" handler="xiuzhouInfo"  isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
		<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs> 
		<odin:editgrid property="grid1" autoFill="false" title="待审核列表"
		      width="780" height="400" isFirstLoadData="true" topBarId="myToolBar">
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		 	 <odin:gridDataCol name="cae001" />
		  	<odin:gridDataCol name="cae003"/>
		  	<odin:gridDataCol name="aab301"/>
		  	<odin:gridDataCol name="cae0005"/>
		  	<odin:gridDataCol name="aab004"/>
		  	<odin:gridDataCol name="aae005"/>
		  	<odin:gridDataCol name="aae006"/>
		  	<odin:gridDataCol name="aab001"/>
		  	<odin:gridDataCol name="aaz001"/>
		  	<odin:gridDataCol name="aab004"/>
		  	<odin:gridDataCol name="aae007" />
		  	<odin:gridDataCol name="aab016" />
		  	<odin:gridDataCol name="aab017" />
		  	<odin:gridDataCol name="aea001" />
		  	<odin:gridDataCol name="cae009" isLast="true"/>
		  	
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" hidden="true" width="60"/>
			<odin:gridColumn  header="操作人" dataIndex="cae003" width="60"/>
		  	<odin:gridColumn  header="操作时间" dataIndex="cae0005" width="80" />
		  	<odin:gridColumn  header="行政区划" dataIndex="aab301" width="80" editor="select" edited="false"/>
		  	<odin:gridColumn  header="电话" dataIndex="aae005"  width="100"/>
		  	<odin:gridColumn  header="地址" dataIndex="aae006"  width="180"/>
		  	<odin:gridColumn   header="单位内码" dataIndex="aaz001" hidden="true" width="120"/>
		  	<odin:gridColumn  header="单位编码" dataIndex="aab001" width="60"/>
		  	<odin:gridColumn  header="单位名称" dataIndex="aab004"  width="130"/>
		  	<odin:gridColumn  header="邮编" dataIndex="aae007"  width="60" />
		  	<odin:gridColumn  header="业务联系人" dataIndex="aab016"  width="80" />
		  	<odin:gridColumn  header="业务联系电话" dataIndex="aab017"  width="90" />
		  	<odin:gridColumn  header="通讯地址" dataIndex="aea001"  width="90" />
		  	<odin:gridColumn  header="备注" width="80" dataIndex="cae009" edited="true" editor="text" isLast="true"/>
		  	
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		
	</odin:form>
<script>
	Ext.onReady(function(){
	   
	   getComInfo(getComAlterInfoSuccess,null,null);
	});
</script>
</odin:base>
</body>
</html>


