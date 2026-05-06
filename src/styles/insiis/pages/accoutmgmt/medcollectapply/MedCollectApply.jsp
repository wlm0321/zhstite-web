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
<script type="text/javascript" src="medcollectapply.js"></script>
<script type="text/javascript" src="getInsureEventInfoFromAc05Stub.js"></script>
<script type="text/javascript" src="computeMedAccountStub.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="getAaz159Stub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
    <odin:buttonForToolBar  text="计算金额(<u>J</u>)" iconCls="iconToolBarBtnCompute" handler="compute"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="getInsureEventInfo"/>

<odin:form action="/com/insigma/siis/local/module/accoutmgmt/medcollectapply/SaveAction.do?method=save">
<table width="100%" >     
<tr>
	<td>
	    <odin:groupBox title="账户信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="aae160"  label="变动原因" codeType="AAE160"  required="true" editor="false"/>
                 <odin:dateEdit property="aae035_str"  label="变动时间" onchange="changetime()" />
                 <odin:select property="eae020"  label="医保险种"  required="true" onchange="getAaz159_"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="aae019"  label="本金"  readonly="true"/>
                 <odin:textEdit property="aae239"  label="利息"  readonly="true"/>
                 <odin:textEdit property="money"  label="账户金额" required="true" readonly="true"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="aae241"  label="退回统筹" value="0" required="true"/>
			   </tr>
		  </table>	    
	    </odin:groupBox>
		<odin:groupBox title="支付信息"> 
		  <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="aae009"  label="开户名"  />
                 <odin:select property="aae008"  label="开户银行名称" codeType="AAE008"/>
                 <odin:textEdit property="aae010"  label="银行帐号" maxlength="40" />
			   </tr>
			   <tr>
			     <odin:select property="eae021"  label="与参保人关系" codeType="EAE021" onchange="changeEae021"/>
			     <odin:textEdit property="aae133"  label="领取人姓名"  />
                 <odin:textEdit property="aae136"  label="领取人证件号" onchange="checkAae136()" />             
			   </tr>			   
			   <tr>
			     <odin:textEdit property="aae005"  label="联系电话" maxlength="20"/>
			     <odin:textEdit property="aae007"  label="对方邮编" maxlength="6" onchange="checkAae007()" />
                 <odin:textEdit property="aae006"  label="对方地址"    />
			   </tr>
			   <tr>
			     <odin:select property="aae145"  label="支付方式" codeType="AAE145" value="21" required="true"/>
			   </tr>
			   <tr>
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="eac001"/>
                 <odin:hidden property="aac003"/>
                 <odin:hidden property="aaz159"/>
                 <odin:hidden property="aaz001"/>
                  <odin:hidden property="aae035"/>
                  <odin:hidden property="aae135"/>
			   </tr>
		  </table>
		</odin:groupBox>                   		
	</td>	
</tr>
</table>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
       var aae035=SysParam.sysdate;
       document.all.aae035.value=aae035.format('Y-m-d');
	});
</script>
</body>
</html>
<tags:SysParam/>

