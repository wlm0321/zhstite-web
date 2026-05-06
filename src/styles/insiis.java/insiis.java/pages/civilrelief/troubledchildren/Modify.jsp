<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
String hkc001=request.getParameter("hkc001");
String aac001=request.getParameter("aac001");
String hkc142=request.getParameter("hkc142");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>困境儿童超龄修改</title>
<odin:head/>
<script type="text/javascript" src="Modify.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<odin:form action="/com/insigma/siis/local/module/civilrelief/troubledchildren/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>
	<td>
	  <odin:groupBox title="困境儿童超龄信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:textEdit property="aac003" label="姓名" readonly="true" disabled="true"/>
				    <odin:select property="aac004" label="性别" codeType="AAC004" disabled="true" readonly="true"/>
				    <odin:textEdit property="aae135" label="身份证" readonly="true" disabled="true"/>
				    <odin:hidden property="aac006"/>
				    <odin:hidden property="hkc001"/>
				</tr>
				<tr>
					<odin:select property="hxk002" label="救助类别" codeType="HXK002" readonly="true" ></odin:select>
					
				</tr>
				<tr>
					<odin:dateEdit property="aae030" label="开始时间" required="true" mask="yyyymmdd" readonly="true"/>
					<odin:dateEdit property="aae031" label="结束时间" required="true" mask="yyyymmdd"/>
				</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

</table>	
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		MDParam = window.dialogArguments;
		document.all.aac001.value = '<%=aac001%>';
		document.all.hkc001.value = '<%=hkc001%>';
		
		query(<%=aac001%>);
	});
</script>
</body>
</html>

