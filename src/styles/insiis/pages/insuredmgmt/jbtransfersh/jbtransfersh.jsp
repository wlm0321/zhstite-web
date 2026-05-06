<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src='jbtransfersh.js'></script>
<script type="text/javascript" src='getAaz159Stub.js'></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td> 
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/jbtransfersh/SaveAction.do?method=save" >
<table width="100%" >  
<tr>
	<td>
		<odin:groupBox title="转入信息"> 

		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071"  value="0" filter="(aaa102 in ('0','1','4','6'))" required="true" onchange="eac071alert"/>
			     <odin:textEdit property="aac077"   label="对方社保机构名称" maxlength="100" required="true"/>
			     <odin:textEdit property="aac076"   label="对方户籍所在地" maxlength="100" required="true"/>		     
			   </tr>
			   <tr>
			   	<odin:textEdit property="eac073"   label="转出村(社区)" maxlength="100" required="true"/>
			  	<odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160" value="30" filter="aaa102 in('30','31')"/>
                 <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="getSIMsg()"/> 	
				 
			   </tr>			    			   			   
			   <tr>	     
                 <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
			   </tr>
			   
			    <odin:textEdit property="aae013"  label="备注" />
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="aae135"/>
			  
			   			
		  </table>
		</odin:groupBox>                 		
	</td>	
</tr>
</table>


</odin:form>
</odin:base>




</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

