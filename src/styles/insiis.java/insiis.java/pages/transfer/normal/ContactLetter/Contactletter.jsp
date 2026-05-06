<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
                
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache");
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
            
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ContactLetter.js"></script>
<script type="text/javascript" src="bestinfoStub.js"></script>
</head>
<body> 
<odin:base> 
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/> 
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>  
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/transfer/SaveAction.do?method=save" method="post">
	<tags:BasicEmpInfo onPersonSelected="setInfo" onPersonCleared=""/>
	<odin:groupBox title="人员基本信息" property="personel">
		<table>
			<tr>
				<odin:textEdit property="aac003" label="姓名" required="true"></odin:textEdit>
				<odin:select property="aac004" label="性别" codeType="AAC004" required="true"></odin:select>
				<odin:textEdit property="aac001" label="原个人编号" required="true"></odin:textEdit>
				<odin:hidden property="eac001"/>
			</tr>
			<tr>
				<odin:textEdit property="aac002" label="社会保障号" required="true"></odin:textEdit>
				<odin:textEdit property="aac010" label="户籍所在地" required="true"></odin:textEdit>				
				<odin:select property="aae140" label="险种" codeType="AAE140" value="10" required="true"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:groupBox title="转移信息" property="transferInfo">
		<table>
			<tr>
				<odin:textEdit property="aae009" label="转入地社保机构开户全称" value="嘉兴市财政局社会保障基金专户"></odin:textEdit>
				<odin:textEdit property="aac155" label="转入地社保机构开户银行" value="浙江省嘉兴市工行营业部"></odin:textEdit>
				 
			</tr>
			<tr>
				<odin:textEdit property="aac078" label="转入地社保机构银行账号" value="120406000904915403-000000002"></odin:textEdit>

				<odin:textEdit property="aae006" label="转入地社保机构联系地址" value="嘉兴市禾兴南路334号"></odin:textEdit>
			</tr>
			<tr>				
				<odin:textEdit property="aae007" label="转入地社保机构邮政编码" value="314000"></odin:textEdit>

				<odin:textEdit property="aae005" label="转入地社保机构联系电话" value="057382053513"></odin:textEdit>
			</tr>
			<tr>
				<odin:select property="aab299" label="转出地行政区划代码" required="true" codeType="AAA027"></odin:select>
				

				<odin:textEdit property="aac080" label="转入地开户银行行号" value="102335006000"></odin:textEdit>
			</tr>
			<tr>						
				<odin:textEdit property="aae011" label="经办人" value="<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>" required="true"></odin:textEdit>
				<odin:dateEdit property="aae036f" label="经办时间" required="true" onchange="changeaae036()"></odin:dateEdit>	
				<odin:hidden property="aae036"/>			
			</tr>
			<tr>
				<odin:select property="lxhlx" label="联系函类型" data="['T01011','转移联系函'],['T05011','转入地发起临时联系函']" required="true"></odin:select>
				<odin:textarea property="aae013" label="备注"></odin:textarea>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
<script>
//	Ext.onReady(function(){
//	document.all.aae011.value='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
//	}
</script>
</body>
</html>

