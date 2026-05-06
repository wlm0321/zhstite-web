<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗退休待遇认定</title>
<odin:head/>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/medicalretirebenefit/MedicalRetireBenefit.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/medicalretirebenefit/basicVerifyStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<br>
<br>  
 
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="qingKong"/>

 
<odin:form styleId="thisForm"  action="/com/insigma/siis/local/module/oldagemgmt/medicalretirebenefit/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="10" >&nbsp;</td>
	</tr>
</table>
<odin:hidden property="flag"/>
<odin:hidden property="zhiguan"/>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="akc021"/>
<odin:hidden property="eae020"/>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="医疗退休待遇信息" >
		   <table width="100%"  cellpadding="0" cellspacing="0" >
		   <odin:tabLayOut/>
		   <tr> 
		   		<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
				<odin:select property="ekc009" label="原医疗人员类别" readonly="true" codeType="akc021"    />
		   </tr>
		   <tr> 	
		    	<odin:dateEdit property="aic162s" label="离退休日期" readonly="true"  required="true" onchange="aic162sChange(this)"/>
		     
		    	<odin:numberEdit property="eae007" label="享受开始时间" readonly="true"   required="true" />
		  		<odin:numberEdit property="ekc008"label="医保基数"   readonly="true"  required="true" />
		   </tr>
		   <tr>
		   		<td colspan="2"><table><tr>
	   			<odin:textEdit property="ekc002y" label="医保缴费年限" width="65" readonly="true"  required="true" onchange="ekc002Change()"/>
	   			<odin:textEdit property="ekc002m" label="&nbsp年" width="50" readonly="true"  onchange="ekc002Change()"/><td style="font:12px">月</td> 
	   			</tr></table></td>   
		   		<odin:textEdit property="aae013" label="备注" readonly="true" colspan="4" width="415" />
		   </tr>
		   <tr>
		   
			<odin:select property="aaz289" label="现征缴规则类别" codeType="AAZ289" required="true" editor="false" width="200" colspan="3" />
		   	<odin:select property="aaz289o" label="退休后征缴参数类别" codeType="AAZ289"    onchange="getInfo"   required="true"  width="200"   colspan="3" />
		   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac004"/><!-- 性别 --> 
<odin:hidden property="ekc002"/><!-- 医保缴费年限 --> 
<odin:hidden property="aaz289_o"/><!-- 退休后征缴参数类别 --> 
</table>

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

