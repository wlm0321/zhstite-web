<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业生育待遇核定</title>
<script type="text/javascript" src="calcMeternitySubsidyStub.js"></script>
<script type="text/javascript" src="calcLastEjc001Stub.js"></script>
<script type="text/javascript" src="canEnjoyStub.js"></script>
<script type="text/javascript"
	src="MaternityBenefit.js"></script>

<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

		<br><table><tr><td height="8"></td></tr></table>
		<tags:BasicEmpInfo onPersonSelected="doSelect"
			onPersonCleared="doReset" />
				<odin:form
		action="/com/insigma/siis/local/module/unemploymentmgmt/maternitysubsidy/SaveAction.do?method=save"
		method="post">
			
			<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>

		<odin:hidden property="aac001" />
		<odin:hidden property="aac004" />
		<odin:hidden property="ejc001" />
		<odin:hidden property="aae135"/><!-- 人员证件编码 -->
        <odin:hidden property="aac003"/><!-- 人员姓名 -->
		<table border="0" align="center" width="100%" cellpadding="0"
			cellspacing="0">
			<tr>
				<td><odin:groupBox title="失业生育待遇核定信息">
					<table border="0" align="center" width="100%" cellpadding="0"
						cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="amc026" label="生育类别" codeType="amc026"
								filter="aaa102 in('0105','0106','0107','0201','0101','0102','0103','0104')"
								value="0104" />
							<odin:dateEdit property="amc020" label="生育发生日期" required="true" onchange="canEnjoyBenefit()"/>
							<td></td>
							<td></td>
						</tr>
						<tr>
							
							<odin:textEdit property="ajc151" label="失业金标准" readonly="true" />
							<odin:textEdit property="emc004" label="生育补助" readonly="false" />
							<td></td>
							<td></td>
						</tr>
						<tr>
							
							<odin:textEdit property="aae005" label="电话" readonly="false" />
							<odin:textEdit property="aae006" label="地址" readonly="false" />
							<td></td>
							<td></td>
						</tr>
						<tr>
							<odin:textEdit property="aae013" colspan="4" label="备注" width="420"/>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<tr>
				<td><odin:groupBox title="支付信息">
					<table width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<td>
							<table cellpadding="0" cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="aae145" label="支付方式" codeType="aae145"
										filter="aaa102 in('0','2','3')" value ="0" required="true"
										onchange="aae145Change" />
									<td></td>
									<td></td>
									<td></td>
									<td></td>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="aaa" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="aae008" label="银行行号" codeType="aae008" />
									<odin:textEdit property="aae010" label="银行帐号" />
									<td></td>
									<td></td>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="bbb" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:textEdit property="eac014" label="收款人姓名"></odin:textEdit>
									<odin:textEdit property="eac015" label="收款人地址" />
									<odin:numberEdit property="eac016" label="收款人邮编"></odin:numberEdit>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="ccc"  cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="eae021" label="与参保人关系" codeType="eae021" onchange ="eae021Change"/>
									<odin:textEdit property="aae133" label="领取人姓名" />
									<odin:textEdit property="aae136" label="证件号码" />
									
								</tr>
							</table>
							</td>
						</tr>

					</table>
				</odin:groupBox></td>
			</tr>
		</table>

	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

