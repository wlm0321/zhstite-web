<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<% String aac001=request.getParameter("aac001");
   String hkc001=request.getParameter("hkc001");
   %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>核定报告</title>
<odin:head/>
<script type="text/javascript" src="ProduceInfo.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>

<odin:MDParam></odin:MDParam>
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
	<odin:buttonForToolBar  text="生成(<U>S</U>)" handler="audit" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/producereport/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="eab009"/>
<odin:hidden property="eab030"/>
<odin:hidden property="aab301"/>
<odin:hidden property="hkc009"/>
<odin:groupBox title="基本信息">
	<table>
	<odin:tabLayOut/>
	<tr>
		<odin:textEdit property="aac003" label="申请人姓名"  required="true"/>
		<odin:textEdit property="aae135" label="身份证号码"  required="true"/>
		<odin:numberEdit property="hkc014" label="家庭人口"  required="true"/>
	</tr>
	<tr>
		<odin:textEdit property="hkc165" label="联系电话"  />
		<odin:textEdit property="hjdz" label="户籍地址"  ></odin:textEdit>
		<odin:textEdit property="aae006" label="住址"  required="true"></odin:textEdit>
	</tr>
	<tr>
		
	</tr>
	</table>
</odin:groupBox>
<odin:groupBox title="家庭收入核定情况">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:numberEdit property="hkc093" label="家庭年收入（元）"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc094" label="家庭年人均收入（元）"  required="true"></odin:numberEdit>
		
	</tr>
	<tr>
		<odin:numberEdit property="hkc095" label="家庭月人均收入（元）"  required="true"></odin:numberEdit>
		<odin:dateEdit property="hkc171" label=" 核查时间" required="true"></odin:dateEdit>
	</tr>
	</table>
</odin:groupBox>
<odin:groupBox title="家庭财产核定情况：房产信息">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:numberEdit property="hkc055" label="处数"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc056" label="总面积"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc057" label="人均面积"  required="true"></odin:numberEdit>
	</tr>
	<tr>
		<odin:textEdit property="hkc058" label="用途"  required="true"></odin:textEdit>
		<odin:dateEdit property="hkc317" label="核查时间" required="true"></odin:dateEdit>
	</tr>
	</table>
</odin:groupBox>
<odin:groupBox title="家庭财产核定情况：车辆情况">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:numberEdit property="hkc059" label="辆数"  required="true"></odin:numberEdit>
		<odin:textEdit property="hkc060" label="车辆品牌"  required="true"></odin:textEdit>
		<odin:textEdit property="hkc061" label="车辆号码"  required="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="hkc062" label="用途"  required="true"></odin:textEdit>
		<odin:dateEdit property="hkc318" label="核查时间" required="true"></odin:dateEdit>
	</tr>
	</table>
</odin:groupBox>
<odin:groupBox title="家庭财产核定情况：金融财产情况">
	<table> 
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:numberEdit property="hkc063" label="存款"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc064" label="股票"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc065" label="基金"  required="true"></odin:numberEdit>
	</tr>
	<tr>
		<odin:numberEdit property="hkc066" label="债券"  required="true"></odin:numberEdit>
		<odin:numberEdit property="hkc067" label="其他"  required="true"></odin:numberEdit>
		<odin:dateEdit property="hkc319" label="核查时间" required="true"></odin:dateEdit>
	</tr>
	</table>
</odin:groupBox>
</odin:form>
<script>
	Ext.onReady(
		function(){
			MDParam = window.dialogArguments;
			query(<%=hkc001%>);
		}
	);
</script>
</odin:base>
</body>
</html>

