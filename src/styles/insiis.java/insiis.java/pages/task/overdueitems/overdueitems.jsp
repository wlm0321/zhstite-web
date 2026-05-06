<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

 <html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
 <title>超期未办事项办结</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="overdueitems.js"></script>
<script type="text/javascript" src="ConcludeStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="办结(<U>S</U>)" handler="conclude" iconCls="iconToolBarBtnSave"/>
	<odin:separator isLast="true"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form styleId="taskzw20Form" action="/com/insigma/siis/local/module/task/overdueitems/ConcludeAction.do?method=Conclude" method="post">
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="业务办结"> 
		   <table>
		      <tr>
		         <td>
		            <odin:textEdit property="projid"   label="统一办件编码" width="180"  required="true" />
		         </td>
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
<tags:SysParam/>
<tags:SysCalControl/>

