<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<script type="text/javascript" src="injuryInfoReg.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<odin:head/>
<title>工伤鉴定信息登记</title>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/injuryinforeg/SaveAction.do?method=save">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="saveInfo" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	</br></br>
<tags:SysParam/>
<table width="98%" align="center">
	<tr>
		<td>
			<odin:groupBox title="业务输入区">
				<table align="center" width="100%"  cellpadding="0" cellspacing="0">
				<odin:tabLayOut/>
					<tr>
						<odin:textEdit property="aae135" onblur="checkIdCard()" label="身份证"></odin:textEdit>
						<odin:select property="elc026" label="鉴定类别" codeType="elc026"></odin:select>
						
						
					</tr>
					<tr>
						<odin:textEdit property="aac003" label="姓名" ></odin:textEdit>
						<odin:select property="aac004" label="性别"  codeType="aac004"></odin:select>
						<odin:textEdit property="aae044" label="工作单位" ></odin:textEdit>
					</tr>
					<tr>
						<odin:textEdit property="elc024" label="工伤鉴定编号"></odin:textEdit>
						<odin:select property="elc023" label="工伤等级" >['1','一级'],['2','二级'],['3','三级'],['4','四级']</odin:select>
						
					</tr>
				</table>
			</odin:groupBox>
		</td>
	</tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

