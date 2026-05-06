<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="NetFiveInsureregApply.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getHistoryApplyInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<body>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="审核(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:ShortcutKey />
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/netdeclare/netfiveinsureregapply/SaveAction.do?method=save" method="post">
<odin:groupBox title="单位信息">
<table>
	<tr>
		<tags:BasicCorpInfoSimple selectSuccess="getOrgInf" dispWidth="540" selectFailure="orgSearch"/>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="单位登记信息">
<table>
   <odin:tabLayOut />
   <tr>		       
	 <odin:textEdit property="aab030" label="税号"  readonly="true" />
	 <odin:textEdit property="aae045" label="法人代表" readonly="true"/>
	 <odin:select property="ezb001" codeType="EZB001" label="单位登录方式"  required="true"/>
   </tr>
   <tr>		       
	 <odin:textEdit property="aae011"  label="单位经办人" maxlength="20"  required="true" />
	 <odin:textEdit property="aae005" label="固定电话" maxlength="30" />
	 <odin:textEdit property="eac101" label="手机" maxlength="20" />
   </tr>   
   <tr>		       
	 <odin:textEdit property="aae006"  label="单位地址" colspan="4" size="77" required="true" />
	 <odin:select property="flag" data="['1','有效'],['9','注销']" label="状态" value="1" required="true"/>
   </tr> 
</table>
</odin:groupBox>
</odin:form>
</body>
</html>

