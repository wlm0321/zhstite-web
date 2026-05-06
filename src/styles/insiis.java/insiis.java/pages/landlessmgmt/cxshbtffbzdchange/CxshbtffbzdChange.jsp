<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
</head>
<body>
<odin:base>
	<script type="text/javascript" src="CxshbtffbzdChange.js"></script> 
	<script type="text/javascript" src="getPersonJbInfoStub.js"></script>  
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/callReportPrint.js"></script>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
 	 <tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />  
	 <odin:form    
		  action="/com/insigma/siis/local/module/landlessmgmt/cxshbtffbzdchange/SaveAction.do?method=save"
		  method="post">      
			 <odin:groupBox title="发放方式"> 
				<table id="myform1" >
						<odin:tabLayOut />  
						<tr>
							<odin:select property="aae145" label="发放方式" 
								codeType="AAE145" required="true"  />
							<odin:select property="aae008" label="银行类别" 
								codeType="AAE008"  />
						</tr>
						<tr> 
							<odin:textEdit property="aae010" label="银行账号"/> 
							<odin:textEdit property="aae009" label="账户名" /> 
						</tr>    
						<tr> <odin:hidden property="aae008_hh" 
								  />
							<odin:hidden property="khmc"  /> </tr>
					    <tr>
					    <odin:hidden property="aaz159" />
						<odin:hidden property="aaz001" /> 
						<odin:hidden property="aaz289" /> 
						<odin:hidden property="aaz157" /> 
						<odin:hidden property="aac001"/>
						<odin:hidden property="aae135"/>
						<odin:hidden property="aac003"/></tr>
				</table>  
				</odin:groupBox>  
</odin:form>   
</odin:base>
</body>
</html>

