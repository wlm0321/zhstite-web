<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老异地转出</title>
<odin:MDParam></odin:MDParam>
<odin:head/>
</head>
<script type="text/javascript" src="oldagetransout.js"></script>
<script type="text/javascript" src="getCheckPersonStub.js"></script>
<script type="text/javascript" src="getTransinformationStub.js"></script>
<script type="text/javascript" src="checkPersonInsureStub.js"></script>
<script type="text/javascript" src="calculateOldAgeTransOutStub.js"></script>
<body>
<odin:base>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:SysParam/>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" />
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldagetransout/SaveAction.do?method=save">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aaz001"/>
<odin:hidden property="aaz159"/>
<odin:hidden property="eac165"/>
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="转出信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			   	<odin:select property="aae140"  label="可转移的险种" onchange="aae140change"  required="true"/>
			    <odin:dateEdit property="aae030" label="终止年月" format="Ym" required="true" onchange="aae030Change()"/>
			   </tr>
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071" filter="aaa102>=2 and aaa102<=3" onchange="eac071change" required="true"/>
			     <odin:textEdit property="aac077"  required="true"  label="对方社保机构名称" maxlength="130" />
			     <odin:textEdit property="aac076"   label="对方单位名称" maxlength="130" />		     
			   </tr>
			   <tr>
			     <odin:textEdit property="eac073"  label="对方开户名" required="true"  maxlength="100"/>
                 <odin:textEdit property="aac080"  label="对方开户银行名称" required="true" />
                 <odin:textEdit property="aac078"  label="对方银行帐号" required="true"  maxlength="80" onchange="getBankMsg()" />
			   </tr>	   			   			   
			   <tr>
			     <odin:select property="aac013"  label="用工形式"  codeType="AAC013"/>
			     <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="check()"/>
                 <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160"  readonly="true" editor="false"  filter="(aaa102 in('60','62'))" />
			   </tr>
			   <tr>		     
			     <odin:textEdit property="aae013"  label="备注" maxlength="100" colspan="6" size=""/>
			   </tr>
			   <tr>	  	 
			   	<odin:checkbox property="checked" label="是否是临时账户人员" onclick="checkPP()"/>
			   </tr>
		  </table>
		</odin:groupBox> 	
	    <odin:groupBox title="账户信息"> 
	      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <tr>	
		         <odin:textEdit property="lastyearmoney"  label="上年末累计储存额(A1)"  readonly="true" size="10"/>		    
                 <odin:textEdit property="lastyearpersonmoney"  label="其中个人部分(P1)"  readonly="true" size="10"/>               
			   </tr>
		       <tr>	
		         <odin:textEdit property="lastyearaccrual"  label="上年末累计储存额在本年利息(A2)"  readonly="true" size="10"/>		    
                 <odin:textEdit property="lastyearpersonaccrual"  label="其中个人部分(P2)"  readonly="true" size="10"/>               
			   </tr>			   
		       <tr>	
		         <odin:textEdit property="thisyearmoney"  label="本年本金(A3)"  readonly="true" size="10"/>		     
                 <odin:textEdit property="thisyearpersonmoney"  label="其中个人部分(P3)"  readonly="true" size="10"/>
			   </tr>
		       <tr>	
		       	 <odin:textEdit property="lateryearmoney"  label="基本养老保险基金转移个人账户总额(A=A1+A2+A3)"  readonly="true" size="10"/>	
                 <odin:textEdit property="lateryearpersonmoney"  label="个人缴费金额小计(P=P1+P2+P3)"  readonly="true" size="10"/>
			     <odin:textEdit property="tcbf"  label="统筹部分"  readonly="true" size="10"/>
			   </tr>			   			   
			   <tr>
				 <odin:textEdit property="zyze"  label="转移合计金额"   size="10" readonly="true"/>
			     <odin:textEdit property="aic042"  label="截止上年末累计缴费月数"  readonly="true" size="10"/> 
			     <odin:textEdit property="aic079"  label="当年缴费月数"  readonly="true" size="10"/>		     		     
			   </tr>			   
		   	   <tr>
		   	     <odin:hidden property="tzqzhys"   style=" color : red;"/>
		   	      <odin:textEdit property="aic001"  label="视同缴费月数"  readonly="true" size="10"/>			  
		   	     <odin:textEdit property="eac020"  label="本年缴费月数调整数"  readonly="true" size="10"/> 
		   	     <odin:textEdit property="lasttime"  label="缴费截止时间"  readonly="true" size="10"/>
		   	   </tr>	   
		  </table>	 	    	    
	    </odin:groupBox>
	</td>	
</tr>
</table>
</odin:form>
<odin:tab id="tab" width="786" height="200">
   <odin:tabModel>
       <odin:tabItem title="缴费指数信息" id="tab2" isLast="true"></odin:tabItem>     
   </odin:tabModel>
   <odin:tabCont itemIndex="tab2" className="tab2">
             <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont> 
</odin:tab> 		

<odin:editgrid property="grid3" applyTo="gridDiv_grid3"  width="784" height="170"  autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aae001" />
	  <odin:gridDataCol name="aic080" />
	  <odin:gridDataCol name="aic079" /> 
	  <odin:gridDataCol name="eac020" />  
	  <odin:gridDataCol name="eac013" />    
	  <odin:gridDataCol name="eac012" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  id="yes" header="年度" width="100" dataIndex="aae001" />
	  <odin:gridColumn  header="缴费基数" width="100" dataIndex="aic020" />
	  <odin:gridColumn  header="缴费月数"  width="80"  dataIndex="eac003" />
	  <odin:gridColumn  header="省年平均工资" width="100" dataIndex="eae026" />
	  <odin:gridColumn  header="缴费月数调整数"  width="100"  dataIndex="eac020" />
	  <odin:gridColumn  header="补缴历年缴费月数"  width="120"  dataIndex="eac013" />
	  <odin:gridColumn  header="补缴历年缴费基数" width="120"   dataIndex="eac012" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<script>
	Ext.onReady(function(){	
		document.all.aae030.value = SysParam.opym;
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

