<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老终止一次性支付</title>
<odin:head/>
<script type="text/javascript" src="shbxtfqc.js"></script>
<script type="text/javascript" src="computeMedAccountStub.js"></script>


<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/shbxtfqc/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac003"/><!-- 姓名 -->
<odin:hidden property="aae135"/><!-- 身份证 -->
<odin:hidden property="eac001"/>
<tags:SysParam/>
<table width="100%">

  <tr>
    <td>
       <odin:groupBox title="单位录入信息">
          <table width="97%" border="0" cellpadding="0" cellspacing="0">
		    <tr>
				<tags:BasicCorpInfoSimple selectSuccess="getUnits" selectFailure="orgSearch" dispWidth="520"/>
			</tr>
		  </table>
       </odin:groupBox>
    </td>
  </tr>

  		
  <tr>
    <td>
     <odin:groupBox title="录入信息">
		
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr>  
		        <odin:numberEdit property="aae140_10" label="企业养老金额" />
		        <odin:numberEdit property="aae140_11" label="机关养老金额" />
		        <odin:numberEdit property="aae140_30" label="工伤金额" />
		   </tr>
		   <tr>		
		  		<odin:numberEdit property="aae140_20" label="医疗金额" />
		        <odin:numberEdit property="aae140_40" label="生育金额" />
		        <odin:numberEdit property="aae140_50" label="失业金额" />
		        
		   </tr>
		   <tr> 
		        <odin:select property="tflx" label="退费类型" codeType="TFLX" required="true"></odin:select>
		        <odin:numberEdit property="aae003" label="退费所属期" required="true" maxlength="6" />
		   		<odin:numberEdit property="totle" label="退费总支付" required="true" readonly="true"/>
		   		
		   </tr>
		   <tr> 
		   		<odin:textEdit property="aae013" label="备注" maxlength="100" colspan="6" size="" />
		   </tr>
		</table>
     </odin:groupBox>     
   </td>
  </tr>

  <tr>
	<td>		   
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter=" aaa102='11'"/>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						
		   					</tr>
		   					<tr>
		   					   <odin:textEdit property="aae010" label="银行帐号" />
		   					   <odin:textEdit property="aae009" label="开户名" />
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   		
		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>
  


</table>

</odin:form>
<script>
	Ext.onReady(function(){	
		odin.setSelectValue("aae145",'11');
		odin.setSelectValue("tflx",'1');
		document.all.aae003.value=<%=new com.insigma.siis.local.util.SysCal().getOpym()%>;
	});
</script>

</odin:base>
</body>
</html>


