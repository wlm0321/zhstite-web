<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保退休待遇终止</title>
<odin:head/>

<script type="text/javascript" src="BenefitTerminate.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchByNameStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/benefitterminate/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aac006"/>

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:textIconEdit property="eac001" label="社保编码" iconClick="openPersonInfoQuery" onchange="eac001Change()"/>	
		    		<odin:textEdit property="aac003" label="姓名" readonly="true"/>
		    		<odin:select property="aac004" label="性别" codeType="aac004" readonly="true"/>
		   		</tr>
		   		<tr> 
		    		<odin:dateEdit property="aac006s" label="出生日期" readonly="true" />
		   			<odin:textEdit property="aae044" label="单位名称" colspan="4" size="77" readonly="true"/>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="农保退休信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
   				<tr> 
		    		<odin:dateEdit property="aic162" label="退休时间" readonly="true" />
		    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" />
		   			<td></td><td></td>
		   		</tr>  
		   		<tr>
		   			<odin:numberEdit property="aic165" label="个人账户总额" readonly="true" decimalPrecision="2" />
		   			<odin:numberEdit property="eic009" label="退休工资" required="true" decimalPrecision="1" readonly="true" />
		   			<td></td><td></td>
		   		</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<odin:tabLayOut/>	
   			<tr> 
      			<odin:select property="eac060" label="终止原因" required="true" codeType="eac060" filter="aaa105='6003'"></odin:select>
	  			<odin:dateEdit property="eac061" label="终止年月" format="Ym" required="true" onchange="eac061Change()"/> 
   				<td></td><td></td>
   			</tr>
   			<tr>
      			<odin:textEdit property="aae013" label="备注" colspan="4" size="77"/>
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

<tags:SysCalControl/>

