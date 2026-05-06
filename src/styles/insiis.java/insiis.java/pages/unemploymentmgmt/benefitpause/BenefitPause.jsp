<%--
 模块名称：失业待遇暂停
 创建者：王义红
 日期：2008-04-22
--%>
<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇暂停</title>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/unemploymentmgmt/benefitpause/BenefitPause.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="doSelect"/>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitpause/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  
<odin:hidden property ="aac001"/>
<odin:hidden property ="ejc001"/>
<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">	
<tr><td>
		<odin:groupBox title="失业待遇相关信息"> 
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">								
			   <tr>	
			     <odin:textEdit property="ajc151" label="核定失业金"  readonly = "true"/> 				  
				 <odin:textEdit property="ajc076" label="核定医疗补助金" readonly = "true" /> 
				 <odin:textEdit property="ajc097" label="核定享受月数"  readonly = "true"size = "10%"/>        		 				
			   </tr>
			   <tr>
			     <odin:textEdit property="eae007" label="待遇享受开始年月"  readonly = "true" />
			     <odin:textEdit property="eae008" label="待遇享受终止年月"  readonly = "true" />   
			   </tr>
	          			             
          </table> 
      </odin:groupBox>  
		<odin:groupBox title="暂停失业待遇输入"> 
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			   <tr>
			     <odin:select property="eac060" label="暂停原因"  codeType="eac060" required="true" filter="aaa105='4001'"/>
			     <odin:dateEdit property="eac061" label="暂停年月"  format="Ym"  readonly="true"/>   
			   </tr>
			   <tr> 
			  	 <odin:textEdit property="aae013" label="备注" colspan="6" width="543"/>
			   </tr>			          			             
          </table> 
      </odin:groupBox>            
		</td></tr>	
		</table>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

