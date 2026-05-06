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
<title>失业待遇转入</title>
<script type="text/javascript" src="fundTransInDetailStub.js"></script>
<script type="text/javascript" src="BenefitTransIn.js"></script>
<script type="text/javascript" src="retriveAjc151Stub.js"></script>
<script type="text/javascript" src="retriveEjc001Stub.js"></script>
<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
		<br>
		<table>
			<tr>
				<td height="8"></td>
			</tr>
		</table>
		<tags:BasicEmpInfo onPersonSelected="retrivePersonInfo" />
			<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefittransin/SaveAction.do?method=save" method="post">
		
		<tags:ShortcutKey />
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="保存(<U>S</U>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>

		<odin:hidden property="aac001" />
		<odin:hidden property="ead137" />
		<odin:hidden property="ead041_s" />
		<odin:hidden property="check" />
		<table border="0" align="center" width="100%" cellpadding="0"
			cellspacing="0">
			<tr>
				<td><odin:groupBox title="待遇转入信息">
					<table border="0" align="center" width="100%" cellpadding="0"
						cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<tags:BasicCorpInfoSimple dispWidth="245" required="true" />
							<odin:select property="eac071" label="转移性质" codeType="eac071" filter="aaa102 in ('0','1','4')" value="0" required="true" />
						</tr>
						<tr>
							<odin:numberEdit property="ejc002" label="转移月数" decimalPrecision="0" required="true"  onchange="ejc002Change()" />
							<odin:numberEdit property="ejc003" label="转移金额" />
						</tr>
						<tr>
							<odin:dateEdit property="aae041" format="Y-m" label="缴费开始年月" onchange="doChangeDate(this)" required="true"/>
							<odin:dateEdit property="aae042" format="Y-m" label="缴费终止年月" onchange="doChangeDate(this)" required="true"/>
						</tr> 
						<tr>
							<odin:textEdit property="aac076" label="缴费单位名称" />
							<odin:textEdit property="aac080" label="开户银行" />
							<odin:textEdit property="aac078" label="银行帐号" />
						</tr>
						<tr>
			   				<odin:textEdit property="aac077" label="转出地经办机构名称" colspan="4" width="410"/> 				  			 	      		 				 
			   			</tr>
					</table>
				</odin:groupBox></td>
			</tr>
		</table>
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

