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
<body>

<odin:base>	
<script type="text/javascript" src="TransinWarrantReg.js"></script>
<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
<script type="text/javascript" src="getPersonTransinWarrantInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:ShortcutKey />
<tags:BasicEmpInfo onPersonSelected="getTransinWarrantRegInfo" onPersonCleared=""/>	
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/transinwarrantreg/SaveAction.do?method=save" method="post">
		<odin:groupBox title="转入单位信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>  
			       <odin:textIconEdit property="eab001" label="单位编码"  required="true" onchange="orgSearch()"/>
			       <odin:textEdit property="aae044" label="单位名称" colspan="4"  readonly="true" size="79"/>
			   </tr>
			   <tr>  
			       <odin:textEdit property="ead138" label="转出机构"  required="true" colspan="6" size="128"/>
			   </tr>
			   <tr>  
			       <odin:textEdit property="aae013" label="备注" maxlength="200" colspan="6" size="128"/>
			   </tr>
			</table>
	    </odin:groupBox>  
		<odin:groupBox title="企业养老转入信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>  
			       <odin:select property="aae140qiye" label="险种编码" codeType="AAE140" filter=" aaa102 = '10' "  onchange="changeAae140qiye" />
			       <odin:select property="ead014qiye" label="社保帐户ID" colspan="4" codeType="EAD014"   filter=" aaa102 in ('50','51','102','241')" size="76"/>
			   </tr>
			</table>
	    </odin:groupBox>  
		<odin:groupBox title="机关养老转入信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>  
			       <odin:select property="aae140jiguan" label="险种编码" codeType="AAE140" filter=" aaa102 = '11' " onchange="changeAae140jiguan"/>
			       <odin:select property="ead014jiguan" label="社保帐户ID" colspan="4" codeType="EAD014"  filter=" aaa102 in ('50','51','102','241')" size="76"/>
			   </tr>
			</table>
	    </odin:groupBox> 
		<odin:groupBox title="基本医疗转入信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>  
			       <odin:select property="aae140yiliao" label="险种编码" codeType="AAE140" filter=" aaa102 = '20' " onchange="changeAae140yiliao" />
			       <odin:select property="ead014yiliao" label="社保帐户ID" colspan="4" codeType="EAD014"  filter=" aaa102 in ('50','51','102','241')" size="76"/>
			   </tr>
			</table>
	    </odin:groupBox> 	    	    
	    <odin:hidden property="aac001"/> 
	    <odin:hidden property="aac003"/> 
	    <odin:hidden property="aae135"/> 
	    <odin:hidden property="aaz001"/>    
</odin:form>
</odin:base>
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
</body>
</html>

