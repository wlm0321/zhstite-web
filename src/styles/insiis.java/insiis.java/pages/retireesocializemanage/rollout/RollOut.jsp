<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>转出</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="RollOut.js"></script>
<script type="text/javascript" src="getEab009ByAac001Stub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/rollout/SaveAction.do?method=save" method="post">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			    <odin:hidden property="aac001"/>
				<odin:hidden property="aac003"/>
				<odin:hidden property="aac004"/>
				<odin:hidden property="aae135"/>
				<odin:hidden property="aac006"/>
			   	<tr>    
			   		<odin:select property="eab009" codeType="eab009" label="原所属镇街道"  size="20"  required="true" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/> 
					<odin:select property="eab0092" codeType="eab009" label="转出后所属镇街道"  size="20" required="true" onchange="changeab009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>
			   	</tr> 
			</table>
		</div>
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="查询条件" collapsible="true"></odin:groupBoxNew>
		<div id="aa">
		 <odin:groupBox title="非关键信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>		   
			   
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   
		   </table>
		</odin:groupBox>
		</div>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	document.getElementById("aa").style.display="none";
	});
</script>
</body>
</html>
<tags:SysCalControl/>

