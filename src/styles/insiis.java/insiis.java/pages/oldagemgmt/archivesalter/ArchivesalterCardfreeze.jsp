<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<script type="text/javascript" src="ArchivesalterCardfreeze.js"></script>
<script type="text/javascript" src="checkMsgStub.js"></script>

<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银行账号更改限制登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/archivesalter/SavefreezeAction.do?method=savefreeze" method="post">
 
   <br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retrieveOldAgeArchiveInfo"/>
   <tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<table width="98%" align="center" >  
<tr>
	<td>
	   <odin:groupBox title="支付信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr>
				 	<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter="aaa102 in ('1000','2020','3000','4000','5000','6000','7000')"/>
			   	 	<odin:textEdit property="aae010" label="银行账号" />
			   	 	<odin:select property="aae100" label="是否限制" codeType="aae100" />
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

