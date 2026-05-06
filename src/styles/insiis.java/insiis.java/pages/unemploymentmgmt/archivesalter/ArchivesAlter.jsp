<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retrieveArchiveStub.js"></script>
<script type="text/javascript" src="ArchivesAlter.js"></script>
<script type="text/javascript" src="checkTermTimeStub.js"></script>
<script type="text/javascript" src=retriveAac001Stub.js></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业档案变更</title>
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
		<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
		<tags:BasicEmpInfo onPersonSelected="retrieveArchiveInfo" />
			<odin:form
		action="/com/insigma/siis/local/module/unemploymentmgmt/archivesalter/SaveAction.do?method=save"
		method="post">
		<tags:ShortcutKey />
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
				handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="失业人员变更信息">
			<table border="0" id="myform1" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple dispWidth="237" />
					<odin:dateEdit property="eae008t" label="领取终止年月" format="Ym" onchange="eae008Change()" required="true" />
					<odin:hidden property="eae008"/>
				
				
				</tr>
				<tr>
					<odin:select property="aae145" label="支付方式" codeType="aae145" />
					<odin:select property="aae008" label="发放银行" codeType="aae008" />
					<odin:textEdit property="aae010" label="银行帐号" />
				</tr>
				<tr>  

				    <odin:select property="eab036" label="所属镇/街道" codeType="EAB036"  onchange="eab036Change"/>
					<odin:select property="eab037" label="所属社区" codeType="EAB037" colspan="4" width="420"/> 	        	 
				   	 
     		   </tr>
				<tr>
							<odin:textEdit property="aae005" label="联系电话"  />
							<odin:textEdit property="aae007" label="邮编"  />
							<odin:textEdit property="aae006" label="联系地址" />
				</tr>
				<tr>
					<odin:textEdit property="aae013" label="备注" colspan="4" width="414" />
					<odin:hidden property="aac001" />
				</tr>
			</table>
		</odin:groupBox>
	</odin:form>
</odin:base>
</body>
</html>

