<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工程项目登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ProjectIsRegistered.js"></script>
<script type="text/javascript" src="produceAab001Stub.js"></script>
<script type="text/javascript" src="produceAaz001Stub.js"></script>


</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/projectisregistered/SaveAction.do?method=save" method="post">
 <table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
  </table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="工程基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="aab001" label="工程项目编码"/>
				 <odin:textEdit property="aab004" label="工程项目名称" required="true"  />
			   </tr>
			   <tr>
			   	 <odin:select property="aab301" label="所属区" codeType="AAB301" required="true" readonly="false" filter="aaa102 in (330402,330403,330411)"/>
				 <odin:dateEdit property="eae278" label="办证日期" required="true"  /> 
			   </tr>
			   <tr>
                 <odin:textEdit property="aab007" label="建设单位名称" required="true"/>				
                 <odin:textEdit property="aab005" label="施工单位名称" required="true"/>
			   </tr>
			   <tr>
				 <odin:textEdit property="aae006" label="工程项目地址" /> 
			     <odin:select property="aae140" label="参保险种" codeType="AAE140" readonly="true" value="30"/> 
			   </tr>
			   <tr>
				 <odin:select property="aab033" label="缴费方式" codeType="AAB033"  required="true"/> 
				 <odin:textEdit property="aab034" label="缴纳费率(‰)" readonly="true" value = "1"/>
			   </tr>
			   <tr>
                 <odin:dateEdit property="eae285" label="开工日期" required="true"  />				
                 <odin:textEdit property="eae286" label="合同天数(具体以开工报告为准)" required="true"/>
                 
               </tr>
			   <tr>				
				<odin:dateEdit property="eae287" label="竣工日期" required="true" onchange="contractDate()" /> 
                 <odin:textEdit property="aae011" label="限额参保人数" />				
			   </tr>
			   <tr>
                 <odin:textEdit property="aae007" label="工程造价(万元)" required="true" value="0" onchange="chackaae058()"/>
				 <odin:textEdit property="aae058" label="缴纳工伤保险费用(元)" value="0" readonly="true"/> 
			   </tr>
			   <tr>
                 <odin:textEdit property="aae045" label="项目负责人" />
				 <odin:textEdit property="aae046" label="身份证号码" readonly="false"/> 
			   </tr>
			</table>
		</odin:groupBox>
	    <odin:groupBox title="支付待遇信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="aae008" label="开户银行名称" codeType="AAE008"/> 
			     <odin:textEdit property="aae009" label="开户名" required="true"/>  
			   </tr>
			   <tr>
			     <odin:textEdit property="aae010" label="开户银行账号" required="true"/> 
			     <odin:textEdit property="aae004" label="单位经办人或联系人" />
			   </tr>
			   <tr>
			     <odin:textEdit property="aae005" label="联系电话" />
			   </tr>
			   <tr>			    
			    <odin:hidden property="aaz001"/>
			   </tr>			   		   
			</table>
		</odin:groupBox>
     </td>
  </tr>
</table>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
       proAab001();
	});
</script>
</html>


