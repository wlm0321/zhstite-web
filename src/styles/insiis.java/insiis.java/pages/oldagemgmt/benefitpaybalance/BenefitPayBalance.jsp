<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇支付结算</title>
<odin:head/>

<script type="text/javascript" src="BenefitPayBalance.js"></script>
<script type="text/javascript" src="payBalanceStub.js"></script>
<script type="text/javascript" src="rollbackStub.js"></script>
<script type="text/javascript" src="transferStub.js"></script>
<script type="text/javascript" src="checkDataStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="W" alt="true" fn="openOpLog" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar isLast="true" text="结算日志(<U>W</U>)"  handler="openOpLog" iconCls="iconToolBarBtnOpLog"/>
</odin:toolBar>

<tags:SysParam/>

<table width="98%">
	<tr>
		<td>
			<odin:groupBox title="待遇支付结算" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:dateEdit property="aae002" label="业务期" format="Ym" colspan="4" onchange="aae002Change()"/>
			   			<td colspan="2">
			   				<table>
			   					<tr>
			   						<td align="center" >
			   							<odin:button text="&nbsp;&nbsp;结&nbsp;&nbsp;算&nbsp;&nbsp;" handler="doCount"/>
			   						</td>
			   					</tr>
			   				</table>
			   			</td>
			   		</tr>
			   		<tr>
			   			<td align="center" colspan="6" >
							<div style="color:red;font-size:12">&nbsp; * 注意: 如果本月已提前发放年终奖,请在结算前先设置系统参数(退休人员年终奖支付年月)!!!</div>
						</td>
			   		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>

	<tr>
		<td>
			<odin:groupBox title="待遇结算回退" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:numberEdit property="eaz035" label="结算号" colspan="4" maxlength="16"/>
			   			<td colspan="2">
			   				<table>
			   					<tr>
			   						<td align="center">
			   							<odin:button text="&nbsp;&nbsp;回&nbsp;&nbsp;退&nbsp;&nbsp;" handler="doback" />
			   						</td>
			   					</tr>
			   				</table>
			   			</td>
			   		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
</table>

<script>
	Ext.onReady(function(){
		document.all.aae002.value = SysParam.pyym;
	});
</script>

</odin:base>
</body>
</html>

