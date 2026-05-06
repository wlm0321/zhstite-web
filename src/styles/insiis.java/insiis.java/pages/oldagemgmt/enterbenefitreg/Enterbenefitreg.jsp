<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="Enterbenefitreg.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="StreetExportStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/enterbenefitconfirm/jiexiStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地生活养老保障金</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/> 
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterbenefitreg/SaveAction.do?method=save" method="post">
<tags:SysParam/>		
   		<odin:groupBox title="人员信息">
   			<table align="center" width="100%">
   			   <odin:tabLayOut/> 
			   <tr>
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="230" selectSuccess="doChange"/>
			   	</tr>				   	
			    <tr>       
     				<odin:dateEdit property="aic162t" label="退休时间"  required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:hidden property="aic162"/>
				  	<odin:select property="aic161"  codeType="aic161" label="退休类别"  value="60" required="true" filter="aaa102 in ('60')"></odin:select>			   
				   <odin:dateEdit property="eae007" label="待遇开始时间"  required="true" format="Ym" onchange="eae007Change()"/>       			
			   	</tr>
			   	<tr>
					<td colspan="2"><table><tr>
					<odin:dateEdit property="aae030" label="&nbsp&nbsp&nbsp征地时间" width="70" format="Ym" readonly="true"/>
					<odin:dateEdit property="aae031" label="—" width="70" format="Ym" readonly="true"/>
					</tr></table></td>
	   				<odin:select property="eic019" label="缴费类型" codeType="AAZ289" size="23" readonly="true"/>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eic020"/>	
	   				<odin:textEdit property="eic020y" label="&nbsp征地缴费年限" width="65" readonly="true"/>
	   				<odin:textEdit property="eic020m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23" />
			   		<odin:textEdit property="aae022" label="土增缴费金额" readonly="true"/>
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>	
		   		<tr>	   				   		
			   		<odin:textEdit property="aae013" label="备注" colspan="6" size="77"/>				   	   		
			   	</tr>
			</table>
		</odin:groupBox>
<odin:groupBox title="待遇核定">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />	
			   <tr>
				<odin:textEdit property="aa" label="基础养老金"     required="true" onchange="eic009change()"/> 				
				<odin:textEdit property="bb" label="2011土征补贴"   readonly="true"/>					
			   </tr>	   
				<tr>
				<odin:textEdit property="eic009" label="发放金额" required="true" onchange="eic009change()"/> 				
				<odin:textEdit property="eac062" label="补发月数"   readonly="true"/>	
				<odin:textEdit property="eac063" label="补发金额"  readonly="true"/>					
			   </tr>			
			</table>
</odin:groupBox>	
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" value="11" required="true" filter="aaa102 in('11')"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 	<tr>
		   			<td>	
		   		 		<table id="aaa" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
				 				<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter="aaa102 in ('1000','2020','3000','4000','5000','6000','7000')"/>
			   	 				<odin:textEdit property="aae010" label="银行账号"/>
			   	 				<odin:textEdit property="eaz049" label="异地开户银行"/>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   	</table>
		</odin:groupBox>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
</odin:form>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>

