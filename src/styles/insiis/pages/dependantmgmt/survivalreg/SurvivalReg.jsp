<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<script type="text/javascript" src="SurvivalReg.js"></script>
<script type="text/javascript" src="findPersonInfoStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生存认证调查登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="doSelected"/>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/survivalreg/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="认证(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
		<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			   <tr>
			    <odin:dateEdit property="aae001" label="年度" format="Y"  readonly="true"/>
			   </tr>
			   <tr>
			   	<odin:textEdit property="aac003" label="姓名" readonly="true"/>
			   	<odin:textEdit property="aae135" label="身份证" readonly="true"/>
			   	<odin:select property="aac004" label="性别"  codeType="AAC004" readonly="true" />
			   </tr>
			   <tr>
			   	<odin:textEdit property="aab001" label="单位编码" readonly="true"/>
			   	<odin:textEdit property="aab004" label="单位名称" readonly="true"/>
			   	<odin:textEdit property="eae007"   label="待遇开始时间" />
			   </tr>
			   
			   <tr>
			    <odin:select property="eac049"   label="救助类型" codeType="EAC049" readonly="true"/>
			    <odin:textEdit property="aae005" label="电话(收件人)"  />
			   	<odin:textEdit property="aae007" label="邮编(收件人)"  />
			   	
			   </tr>
			   <tr>
			   	<odin:textEdit property="aae006" label="地址(收件人)" colspan="6" width="542"/>
			   </tr>
			   <tr>
			    <odin:select property="aae008"   label="委托发放银行" codeType="AAE008" readonly="true"/>
			    <odin:textEdit property="aae010" label="银行帐号"  readonly="true" />
			   	<odin:textEdit property="eaz049" label="异地开户银行"   readonly="true"/>
			   
			   </tr>
			   <tr>
			     <odin:textEdit property="eac016" label="邮编(收款人)"  readonly="true"/>
			   	 <odin:textEdit property="eac015" label="地址(收款人)" colspan="4"  width="416" readonly="true"/>
			   </tr>
			    
			   <tr> 
			  	  <odin:textEdit property="aae013" label="备注" colspan="6" width="542"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="aaz001"/>
			   	 <odin:hidden property="eae003"/>
			   	 <odin:hidden property="aaz159"/>
			   </tr>
			</table>
		</odin:groupBox> 	

 
</odin:form>
<script>
	Ext.onReady(function(){
	
		document.all.aae001.value=SysParam.pyym.toString().substring(0,4); //默认设置页面年度	

	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

