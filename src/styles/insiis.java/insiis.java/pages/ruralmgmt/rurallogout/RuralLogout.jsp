<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保人员注销</title>
<odin:head/>

<script type="text/javascript" src="RuralLogout.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="loadBasicMessage1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/corpInfoSearchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/rurallogout/SaveAction.do?method=save" method="post">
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

<tags:SysParam/>

<table width="98%" align="center">
  		<tr>
			<td colspan="2">
				<odin:groupBox title="查询条件">
					<table cellpadding="0" cellspacing="0" width="98%">
			   		<odin:tabLayOut/>
			   			<tr>
			   				<odin:textIconEdit property="eab001" label="单位编码" iconClick="openCopInfoQuery" onchange="eab001Change()" />
							<odin:textEdit property="aae044" label="单位名称" />
							<td></td><td></td>
			   			</tr>
			   			<tr>
			   				<odin:textIconEdit property="eac001" label="社保编码" iconClick="openPersonInfoQuery" onchange="eac001Change()" />
			   				<td></td><td></td>
			   				<td width="60" colspan="2">
		   					<table>
		   						<tr>
		   							<td>
		   								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		   							</td>
		   							<td align="center" >
		   								<odin:button text="查 询" handler="doQuery"/>
		   							</td>
		   						</tr>
		   					</table>
		   					</td>
			   			</tr>
			   		</table>
			   	</odin:groupBox>		
			</td>
		</tr>
  		<tr>
			<td>
				<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
				<odin:gridSelectColJs name="aac008" codeType="aac008" ></odin:gridSelectColJs>  
	
				<odin:editgrid property="list" title="在职人员查询结果" autoFill="false" width="778" height="350" beforeedit="doReady" sm="row">
					<odin:gridDataModel>
						<odin:gridDataCol name="check"/>
						<odin:gridDataCol name="aac001"/>
						<odin:gridDataCol name="eac001"/>
	  					<odin:gridDataCol name="aac003"/>
	  					<odin:gridDataCol name="aac004"/>
	  					<odin:gridDataCol name="aae135"/>
	  					<odin:gridDataCol name="aac006"/>
	  					<odin:gridDataCol name="aac008"/>
	  					<odin:gridDataCol name="aae058"/>
	  					<odin:gridDataCol name="eae046"/>
	  					<odin:gridDataCol name="aae006"/>
	  					<odin:gridDataCol name="aae013" isLast="true"/>
					</odin:gridDataModel>
					<odin:gridColumnModel>
		 				<odin:gridRowNumColumn/>
		 				<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
						<odin:gridColumn  header="" dataIndex="aac001" width="70" hidden="true" edited="false"/>
						<odin:gridColumn  header="社保编码" dataIndex="eac001" width="100" edited="false"/>
						<odin:gridColumn  header="姓名" dataIndex="aac003" width="70" edited="false"/>
						<odin:gridColumn  header="性别" dataIndex="aac004" width="50" editor="select" codeType="AAC004" edited="false"/>
						<odin:gridColumn  header="证件号码" dataIndex="aae135" width="120" edited="false"/>
						<odin:gridColumn  header="出生日期" dataIndex="aac006" width="80" edited="false"/>
						<odin:gridColumn  header="参保状态" dataIndex="aac008" width="70" editor="select" codeType="AAC008" edited="false"/>	
						<odin:gridColumn  header="缴费金额" dataIndex="aae058" width="80" edited="false"/>
						<odin:gridColumn  header="缴费时间" dataIndex="eae046" width="80" edited="false"/>
						<odin:gridColumn  header="地址" dataIndex="aae006" width="140" edited="false"/>
						<odin:gridColumn  header="备注" dataIndex="aae013" width="100" edited="false" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
		       				data:[]
		   				}
					</odin:gridJsonData>		
				</odin:editgrid>
			</td>
		</tr>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz001"/>	
<odin:hidden property="itemsData"/>
 
</table>

</odin:form>
</odin:base>
</body>
</html>

