<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗年限重新核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<script type="text/javascript" src="YLnxheding.js"></script> 
<script type="text/javascript" src="loadNXInfoStub.js"></script> 
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/oldagemgmt/ylnxheding/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo"/>


<tags:ShortcutKey/>
<odin:hidden property="aac001"/>
<odin:hidden property="aaz001"/>
<odin:hidden property="aae042"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:groupBox title="人员参保信息"> 
  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
       <tr>
	   		<odin:numberEdit property="eac003" disabled="true"  label="养老月数" />
	   		 <odin:numberEdit property="eac004" disabled="true" label="医保月数" />
	   </tr>
	   <tr>
	       <odin:numberEdit property="eac005" disabled="true" label="医保补缴月数" />
	   </tr>
  </table>

</odin:groupBox>
</odin:form>
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

