<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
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
<script type="text/javascript" src="DBaccoutAlertStub.js"></script>
<script type="text/javascript" src="OldAccountCalculateStub.js"></script>
<script type="text/javascript" src="getAccounttcbfStub.js"></script>
<script type="text/javascript" src="checkPersonOldAgeInsureStateStub.js"></script>
<script type="text/javascript" src="getAccountBalanceacCrualStub.js"></script>
<script type="text/javascript" src="oldagetransoutapply.js"></script>
<script type="text/javascript" src="getOldAgePayBaseInfoStub.js"></script>
<script type="text/javascript" src="checkPersonIsOldageTransferOrNotStub.js"></script>
<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
<script type="text/javascript" src="getTransinformationStub.js"></script>
<script type="text/javascript" src="getAccInfoStub.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" />

<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/SaveAction.do?method=save">
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="转出信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071" filter="aaa102>=2 and aaa102<=3" required="true" onchange="tcbfchang"/>
			     <odin:textEdit property="aac077"  required="true"  label="对方社保机构名称" maxlength="130" />
			     <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="130" />		     
			   </tr>
			   <tr>
			     <odin:textEdit property="eac073"  label="对方开户名" required="true"  maxlength="100"/>
                 <odin:textEdit property="aac080"  label="对方开户银行名称" required="true" />
                 <odin:textEdit property="aac078"  label="对方银行帐号" required="true"  maxlength="80" />
			   </tr>	   			   			   
			   <tr>
			     <odin:select property="aac013"  label="用工形式"  codeType="AAC013"/>
			     <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="getSIMsg()"/>
                 <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160"  editor="false"  filter="(aaa102 in('60','62'))" />
			   </tr>
			  	
			   <tr>		
			    <odin:select property="aae141" label="转出险种"    codeType="AAE140"    required="true"  filter="aaa102>=10 and aaa102<=13"   onchange="returnChenk" />		     
			     <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
			     <odin:textEdit property="aae013"  label="备注" maxlength="100"/>
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="aae140"/>
			      <odin:hidden property="eac165"/>
			   </tr>
			   <tr>
			   	<odin:checkbox property="checked" label="是否是临时账户人员"  onchange="checkPP()"/>	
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
			   <!--  
		       <tr>	
		         <odin:textEdit property="thisyearaccrual"  label="本年利息(A4)"  readonly="true"  size="8"/>		     
                 <odin:textEdit property="thisyearpersonaccrual"  label="其中个人部分(P4)"  readonly="true" size="8"/>
			   </tr>
			   -->
		       <tr>	
		       	 <odin:textEdit property="lateryearmoney"  label="基本养老保险基金转移个人账户总额(A=A1+A2+A3)"  readonly="true" size="10"/>	
                 <odin:textEdit property="lateryearpersonmoney"  label="个人缴费金额小计(P=P1+P2+P3)"  readonly="true" size="10"/>
			      			<odin:textEdit property="tcbf"  label="统筹部分"  onchange="tcbfchang()" size="10"/>
			   </tr>			   			   
			   <tr>
				 <odin:textEdit property="zyze"  label="转移合计金额"   size="10" readonly="true"/>
			     <odin:textEdit property="aic042"  label="截止上年末累计缴费月数"  readonly="true" size="10"/> 
			     <odin:textEdit property="aic079"  label="当年缴费月数"  readonly="true" size="10"/>		     		     
			   </tr>			   
		   	   <tr>
		   	     <odin:hidden property="tzqzhys"   style=" color : red;"/>
		   	      <odin:textEdit property="aae200"  label="视同缴费月数"  readonly="true" size="10"/>			  
		   	     <odin:textEdit property="eac020"  label="本年缴费月数调整数"  readonly="true" size="10"/> 
		   	     <odin:textEdit property="lasttime"  label="缴费截止时间"  readonly="true" size="10"/>
		   	   </tr>	   
		  </table>	 	    	    
	    </odin:groupBox>

		<!--                 		
		<odin:groupBox title="统帐前账户"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		  	   <tr> 
			     <odin:textEdit property="a11"  label="93年前视同缴费月数"  />               		     
			     <odin:textEdit property="a12" label="85年前7月至91年前实际缴费月数" />
			   </tr>
		  </table>
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">		  
			   <tr>
			     <odin:textEdit property="a13"  label="93缴费月数" size="2"  disabled="true"/>
                 <odin:textEdit property="a14"  label="94缴费月数" size="2" disabled="true"/>
                 <odin:textEdit property="a15"  label="95缴费月数" size="2" disabled="true"/>
                 <odin:textEdit property="a16"  label="96缴费月数" size="2" disabled="true"/>
                 <odin:textEdit property="a17"  label="97缴费月数" size="2" disabled="true"/>
                 <odin:textEdit property="a18"  label="98缴费月数" size="2" disabled="true"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="a19"  label="93缴费基数" size="2"  disabled="true"/>
                 <odin:textEdit property="a20"  label="94缴费基数" size="2" disabled="true"/>
                 <odin:textEdit property="a21"  label="95缴费基数" size="2" disabled="true"/>
                 <odin:textEdit property="a22"  label="96缴费基数" size="2" disabled="true"/>
                 <odin:textEdit property="a23"  label="97缴费基数" size="2" disabled="true"/>
                 <odin:textEdit property="a24"  label="98缴费基数" size="2" disabled="true"/>
			   </tr>		   
		  </table>
		</odin:groupBox> 
	   -->                  		
	</td>	
</tr>
</table>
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
	  <odin:gridColumn  header="实缴缴费基数和" width="100" dataIndex="aic080" />
	  <odin:gridColumn  header="缴费月数"  width="80"  dataIndex="aic079" />
	  <odin:gridColumn  header="省年平均工资" width="100" dataIndex="eaa023" />
	  <odin:gridColumn  header="缴费月数调整数"  width="100"  dataIndex="eac020" />
	  <odin:gridColumn  header="补缴历年缴费月数"  width="120"  dataIndex="eac013" />
	  <odin:gridColumn  header="补缴历年缴费基数和" width="120"   dataIndex="eac012" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费记账信息" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountout"  width="784" height="320" topBarId="btnToolBar" autoFill="false"  afteredit="changes">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="aaa027" />
	<odin:gridDataCol name="aae041" />
	<odin:gridDataCol name="aae042" />
	<odin:gridDataCol name="aae180" />
	<odin:gridDataCol name="aaa042" />
	<odin:gridDataCol name="aaa043" />
	<odin:gridDataCol name="aaa041" />
	<odin:gridDataCol name="eac021" />
	<odin:gridDataCol name="eac022" />
	<odin:gridDataCol name="eac023" />
    <odin:gridDataCol name="eac024" />
	<odin:gridDataCol name="eac027" />
	<odin:gridDataCol name="eac028" />
	<odin:gridDataCol name="aae002" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" maxLength="6" edited="true" editor="number" renderer="gridEdit" selectOnFocus="true"/>
	<odin:gridColumn header="应缴开始时间" width="80" dataIndex="aae041" edited="true" editor="number" renderer="gridEdit" selectOnFocus="true" />
	<odin:gridColumn header="应缴结束时间" width="80" dataIndex="aae042" edited="true" editor="number" renderer="gridEdit" selectOnFocus="true"/>
	<odin:gridColumn header="缴费月数" width="80" dataIndex="eac003" edited="true" editor="number" renderer="gridEdit" selectOnFocus="true"/>
	<odin:gridColumn header="月缴费基数" width="80" dataIndex="aae180" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="单位应缴比例" width="80" dataIndex="aaa042" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="单位划入个帐比例" width="120" dataIndex="aaa043" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="个人应缴比例" width="80" dataIndex="aaa041" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="当年记账小计" width="80" dataIndex="eac021" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="当年记账个人部分" width="120" dataIndex="eac022" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="当年记账利息小计" width="100" dataIndex="eac023" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="当年记账利息个人部分" width="120" dataIndex="eac024" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="累计储存额小计" width="100" dataIndex="eac027" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="累计储存额个人部分" width="120" dataIndex="eac028" renderer="gridEdit" selectOnFocus="true" edited="true" editor="number" />
	<odin:gridColumn header="年度" width="80" dataIndex="aae001" editor="number"  />
	<odin:gridColumn header="到账日期" width="80" dataIndex="aae079" editor="number" edited="true"  isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

