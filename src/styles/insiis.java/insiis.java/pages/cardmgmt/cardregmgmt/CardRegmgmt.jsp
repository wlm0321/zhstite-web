<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CardRegmgmt.js"></script>
<script type="text/javascript" src="initQueryStub.js"></script>

</head>

<body onload="init()">


<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>

<odin:form action="/com/insigma/siis/local/module/cardmgmt/cardregmgmt/SaveAction.do?method=save" method="post">
	
			<odin:groupBox title="废卡登记信息" width="100%">
				<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						
						<tr>
							<odin:select property="aaa121" codeType="AAA121" filter="aaa105='card'" readonly="true" required="true" label="卡管理业务类型"/>
							<odin:select property="eaz121" codeType="EAZ121" required="true" label="废卡类型" />
							<odin:numberEdit property="eaz042"  required="true"  label="卡数量"/>
							
						</tr>
						<tr>
						   <odin:textEdit property="aae013" colspan="6" size="" label="备注"/>
						</tr>
				</table>
			</odin:groupBox> 
			<odin:groupBox title="成品卡库存数量" width="100%">
				<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						
						<tr>
						    <odin:textEdit property="eaz042_1" readonly="true" label="零星制卡数量"/>
							<odin:textEdit property="eaz042_2" readonly="true" label="卡商批量制卡数量"/>
							<odin:textEdit property="eaz042_3" readonly="true" label="已发放卡数量"/>
						</tr>
						
						
						<tr>
						    <odin:textEdit property="eaz042_10" readonly="true" label="成品卡库存数量"/>
							
						</tr>
				</table>
			</odin:groupBox> 
			<odin:groupBox title="废卡余量" width="100%">
				<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						
						
						<tr>
						    <odin:textEdit property="eaz042_4" readonly="true" label="废卡登记数量"/>
							<odin:textEdit property="eaz042_5" readonly="true" label="退回卡商废卡数量"/>
							<odin:textEdit property="eaz042_6" readonly="true" label="销毁废卡数量"/>
						</tr>
						
						<tr>
						   
							<odin:textEdit property="eaz042_11" readonly="true" label="废卡余量"/>
							
						</tr>
				</table>
			</odin:groupBox> 
			<odin:groupBox title="空卡库存数量" width="100%">
				<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						
					
						<tr>
						    <odin:textEdit property="eaz042_7" readonly="true" label="空白卡入库数量"/>
							<odin:textEdit property="eaz042_8" readonly="true" label="零星制卡数量"/>
							<odin:textEdit property="eaz042_9" readonly="true" label="制卡过程废卡数量"/>
						</tr>
						<tr>
						 
							<odin:textEdit property="eaz042_12" readonly="true" label="空卡库存数量"/>
						</tr>
				</table>
			</odin:groupBox> 
	</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){			
	odin.setSelectValue("aaa121",MDParam.param2);
	
	
	
});

</script>


</body>
</html>

