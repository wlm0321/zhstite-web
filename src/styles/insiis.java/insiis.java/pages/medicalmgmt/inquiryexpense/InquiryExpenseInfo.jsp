<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居民医保调查</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="Inquiryexpense.js"></script>
<script type="text/javascript" src="getPersonInquiryInfoStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true"  fn="deleteInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/inquiryexpense/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae016s"/>
<odin:hidden property="eaz032"/>
<div id="basicinfo">
 <table >
 	<tr>
 		<odin:select property="aae016" label="调查状态" data="['0','调查中'],['1','调查结束']" editor="false" value="0" />
 		<odin:select property="eab004" label="调查结果" codeType="EAB004" size="20" />
 		<odin:textEdit property="ekc001" label="受理编号" size="20" />
 	</tr>
 	<tr>
 		<odin:textarea property="eab001" label="调查重点" cols="113" rows="4" colspan="6" />
 	</tr>
 	<tr>
 		<odin:textarea property="eab002" label="调查结论及分析" cols="113" rows="6" colspan="6" />
 	</tr>
 	<tr>
  		<odin:textarea property="eab003" label="调查结论" cols="113" rows="4" colspan="6" />
 	</tr>
 	<tr>
 		<odin:textarea property="aae013" label="备注"  maxlength="113" rows="4" colspan="6" />
 	</tr>
 </table>
 </div>
  </odin:form>
 </odin:base>
<script>
	Ext.onReady(function(){
		var obj = window.dialogArguments;
	    var aac001=obj.aac001;
		var ekc001=obj.ekc001;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    	document.all.aac001.value=aac001;
		    if(ekc001>0&&ekc001!=null){
		    	document.all.ekc001.value=ekc001;
			    var bsdto={};
		      		bsdto.aac001=aac001;
		      		bsdto.ekc001=ekc001;
				getcheckRetrieAdminAudit(bsdto,getcheckRetrieAdminAuditSuccess,fail);
		    }
	    }
	});
</script>
</body>
</html>

