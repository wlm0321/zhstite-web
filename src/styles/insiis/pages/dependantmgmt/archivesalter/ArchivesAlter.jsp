<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="ArchivesAlter.js"></script>
<script type="text/javascript" src="retrieveDependantArchiveStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>供养档案变更</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
   
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retrieveArchiveInfo"/>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/archivesalter/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
		<odin:groupBox title="救助人员变更信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:select property="eac049" codeType="eac049" label="人员类型" required="true"/>
			     <odin:select property="aae144" codeType="aae144" label="人员关系" required="true"/>
			     <odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true"/>
			   </tr>
			   <tr>
			   	 <tags:BasicCorpInfoSimple required="true" dispWidth="240"/>			   			     			     
			     <odin:dateEdit property="eae008" label="待遇享受终止年月" format="Ym"/>
			   </tr>
			   <tr>
			   	 <odin:select property="aic333" codeType="aic333" label="孤寡标志"/>			     
			     <odin:textEdit property="eac014" label="收款人姓名"/>
			   </tr>
				<tr style="none"> 
<!--				 <odin:hidden property="aae005" />-->
				 <odin:hidden property="eac101" />
<!--				 <odin:hidden property="aae006" />-->
				 <odin:hidden property="eae003" />
				</tr>
			   <tr>
			   	 <odin:select property="aae145" label="支付方式" codeType="aae145"    filter=" aaa102 in (11)"   value="11"  required="true"/>			   	 
			   	 <odin:select property="aae008" label="发放银行" codeType="aae008"/>	
			   	 <odin:textEdit property="aae010" label="银行帐号"/>		   	 
			   </tr>				
			   <tr>

				 <odin:textEdit property="eaz049" label="异地银行名称"/>
			   	 <odin:textEdit property="aae009" label="银行账户名称"/>			   
			   </tr>
			   <tr>		
			     <odin:textEdit property="eac015" label="收款人地址" colspan="4" width="406" />
			     	  <odin:textEdit property="eac016" label="收款人邮编"/>		   	 	
			   </tr>
			   <tr>
			    <odin:textEdit property="aae005" label="电话(收件人)"  />
			   	<odin:textEdit property="aae007" label="邮编(收件人)"  />
			   	
			   </tr>
			   <tr>
			   	<odin:textEdit property="aae006" label="地址(收件人)" colspan="4" width="406"/>
			   </tr>
			   <tr>
			   	 <odin:textEdit property="aae013" label="备注" colspan="4" width="406"/>
			   	 
			   	 <odin:hidden property="aac001"/>
			   </tr>
			</table>
		</odin:groupBox> 	
</odin:form>
</odin:base>
</body>
</html>


