<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>职转居保养老</title>
<odin:head/>

<script type="text/javascript" src="jbJobsecuritytransfer.js"></script>
<script type="text/javascript" src="CountyearmStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="checkpeopleStub.js"></script>
<script type="text/javascript" src="findpeopleStub.js"></script>
<script type="text/javascript" src="checkAc69Stub.js"></script>
<script type="text/javascript" src="jbcheckpeopleStub.js"></script>


<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbJobsecuritytransfer/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出身日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="折算原因" required="true" codeType="EAC060"  filter="aaa105='6003'"  value="600303"></odin:select>
	  			<odin:dateEdit property="eac061" label="折算年月" format="Ym" required="true" onchange="eac061Change()"/> 
   			</tr>
   			<!--  <tr>
   				<odin:numberEdit property="eic007" label="个人帐户应支付" readonly="true"  />
      			<odin:numberEdit property="eic007s" label="利息" readonly="true"  />
      			<odin:numberEdit property="eac046" label="支付总额" readonly="true"  />
   			</tr>
   			-->
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="eic005" label="个人帐户存储金额" readonly="true" />
      			<odin:numberEdit property="eic014" label="指数化月平均工资" readonly="true" />
      			<odin:numberEdit property="eac046" label="可折算总金额" readonly="true" />
   			</tr>	
   			<tr> 
   			<odin:numberEdit property="aac180" label="当期平均缴费标准额" readonly="true" />
   			<odin:numberEdit property="aac179" label="折算年数" readonly="true" />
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

