<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>通用申报</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="shenbao.js"></script>
</head>
<body>
<odin:base>



<br>
<br>
<tags:BasicEmpInfo   onPersonSelected="checkRetrieAdminAudit" />


<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/accoutmgmt/YGZWpublic/shenbao/SaveAction.do?method=save" method="post">
<odin:groupBox title="单位信息">
				<table width="101%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="setInfo2" dispWidth="554" selectFailure="orgSearch" />
					</tr>
			    </table>		       
		    </odin:groupBox>

<odin:groupBox title="业务类型信息" property="groupBox">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:select property="aaa121" required="true" label="业务类型" codeType="AAA121" filter="aaa102 in('F14','F09','F10','F11','F12','F13')"></odin:select>
   </tr>
   <tr>
     <odin:hidden property="eac001"/>
     <odin:hidden property="aac001"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aae135"/>
   </tr>
</table>
</odin:groupBox>

</odin:form>
</odin:base>
</body>
</html>

