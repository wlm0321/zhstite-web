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
<script type="text/javascript" src="zhuanylianxihan.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>
<script type="text/javascript" src="get7102aaz308Stub.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" onPersonCleared=""/>


<odin:form action="/com/insigma/siis/local/module/accoutmgmt/zhuanylianxihan/SaveAction.do?method=save" >
 <odin:groupBox title="转入信息"> 
<table width="100%" >  
  <tr>
     <odin:select property="eac071"  label="转移类型" codeType="EAC071"  value="0" filter="(aaa102 in ('0','1','4','6'))" required="true"/>
     <odin:textEdit property="aac077"   label="对方社保机构名称" maxlength="100"/>
     <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="100" />
  </tr>
  <tr>
    <odin:textEdit property="aae007"  label="联系方式"   maxlength="20" required="true"/>
  </tr>
  <tr>	     
    <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160" value="30" filter="aaa102 in('30','31')"/>
    <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="getSIMsg()"/> 	
 	<odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
  </tr>
  <tr>
     <odin:select property="aaa121"  label="转入类别" required="true" codeType="AAA121" onchange="getSIMsg()" value='' filter="aaa102 in ('A20025','A20023')"/>
     <odin:textEdit property="aae013"  label="备注(原参保地手册号)" maxlength="100" colspan="6" size=""/>
  </tr>
  <tr>	   
  	<odin:hidden property="eac073"/>
  	<odin:hidden property="aac080"/>
  	<odin:hidden property="aac078"/>
  
  
    <odin:hidden property="aac001"/>
    <odin:hidden property="aac003"/>
    <odin:hidden property="eac001"/>
    <odin:hidden property="aaz159"/>
    <odin:hidden property="aae135"/>
    <odin:hidden property="ead137"/>
    <odin:hidden property="aaa027_1"/>
    <odin:hidden property="saveflag"/>
    <odin:hidden property="saveflag1"/>
    <odin:hidden property="flagcheck"/>
    <odin:hidden property="aaz308_7102"/>
  </tr>
</table>
</odin:groupBox>    	
</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		document.all.saveflag.value="0";
		document.all.saveflag1.value="0";
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    document.all.aaz308_7102.value='<%=request.getParameter("aaz308")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	    get7102();
	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

