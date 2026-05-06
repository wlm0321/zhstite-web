<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊费用支付</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SpecialChargesPay.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/specailchargespay/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
			<odin:groupBox title="业务信息">
				<table>
				<tr>
	                <odin:hidden property="aac001"/>
	                <odin:hidden property="aac003"/>
	                <odin:hidden property="aae135"/>
	                <odin:hidden property="eac001"/>
				    <odin:select property="aae140" label="险种类型" codeType="AAE140" editor="false"/>									
					<odin:textEdit property="aae024" label="支付金额"   />
					<odin:select property="ead130" label="收入支出" codeType="EAD130"/>
				
				</tr>			
				<tr>
					<odin:textEdit property="eaz040" label="原因" size="80" required="true" colspan="4"></odin:textEdit>
				</tr>
				<tr>
				   
				   <odin:textEdit property="aae009"  label="开户名"   />
				   <odin:textEdit property="aae136"  label="身份证"   />
				</tr>
				<tr>
			     <odin:select property="aae008"  label="开户银行"   codeType="AAE008"/>
			    
                 <odin:textEdit property="aae010"  label="银行帐号"    />
			   </tr>	
			</table>
			</odin:groupBox>

</odin:form>

</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

