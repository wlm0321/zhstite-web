<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkPersonAae140Stub.js"></script>
<script type="text/javascript" src="oldagetransinapply.js"></script>
<script type="text/javascript" src="checkPersonOldAgeInsureStateStub.js"></script>
<script type="text/javascript" src="checkPersonIsOldageTransferOrNotStub.js"></script>
<script type="text/javascript" src="computeOldAgeAccountStub.js"></script>
<script type="text/javascript" src="computeOldAgePayBaseExponentStub.js"></script>
<script type="text/javascript" src="getProvinceAveragePayBaseStub.js"></script>
<script type="text/javascript" src="getAverageOldAgePayBaseStub.js"></script>
<script type="text/javascript" src="aae140checkStub.js"></script>
<script type="text/javascript" src="cheakAc43Stub.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>
<script type="text/javascript" src="saveSIInfoStub.js"></script>

<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="临帐联系函(<U>P</U>)" handler="inprint3" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="临帐申请表(<U>Q</U>)" handler="inprint4" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="临帐通知书(<U>Q</U>)" handler="inprint5" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="联系函(<U>P</U>)" handler="inprint" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="申请表(<U>Q</U>)" handler="inprint2" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
    <odin:buttonForToolBar text="计算(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
      <odin:buttonForToolBar text="检查(<U>J</U>)" handler="checkss" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" onPersonCleared=""/>


<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/SaveAction.do?method=save" >
<table width="100%" >  
<tr>
	<td>
		<odin:groupBox title="转入信息"> 
		<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				  	<tr>
				  	<td colspan="6">	    		   			    		   
					 <odin:select property="aae140" label="险种"  editor="false"   required="true" size="100" onchange="changeAae140"/>  
					</td>
					</tr>
		</table>
		<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540"  required="true" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
		</table>
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071"  value="0" filter="(aaa102 in ('0','1','4','6'))" required="true" onchange="eac071alert"/>
			     <odin:textEdit property="aac077"   label="对方社保机构名称" maxlength="100"/>
			     <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="100" />		     
			   </tr>
			   <tr>
			   <odin:hidden property="eac073"/>
			   <odin:hidden property="aac080"/>
			   <odin:hidden property="aac078"/>
			   </tr>
			    			   			   
			   <tr>	     
                 <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160" value="30" filter="aaa102 in('30','31')"/>
                 <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="getSIMsg()"/> 	
				 <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
			   </tr>
			   <tr>	   
			     <odin:textEdit property="aae013"  label="备注(原参保地手册号)" maxlength="100" colspan="6" size=""/>
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="aae135"/>
			     <odin:hidden property="ead137"/>
			     <odin:hidden property="aaa027_1"/>
			       <odin:hidden property="saveflag"/>
			        <odin:hidden property="saveflag1"/>
			     <odin:hidden property="flagcheck"/>
			   </tr>
			   			<tr>	  	 <odin:checkbox property="checked" label="是否是临时账户人员"  onchange="checkPP()"/>	</tr>
		  </table>
		</odin:groupBox>                 		
	</td>	
</tr>
<tr>
    <td>
	    <odin:groupBoxNew contentEl="div_enter" property="mygroupBoxEnter" title="录入信息" collapsible="true" collapsed="false"></odin:groupBoxNew>
	    <odin:groupBoxNew contentEl="div_zh" property="mygroupBox1" title="账户信息" collapsible="true" collapsed="true"></odin:groupBoxNew>
	    <div id="div_enter">
	    	<table border="0" id="myformenter" align="center" width="100%"  cellpadding="0" cellspacing="0">
	    		<tr>
		    		<odin:textEdit property="enterA10"  label="98年前账户额" maxlength="10" onchange="computeEnter()" value="0"/>	
		    		<odin:textEdit property="enterA11"  label="上年末累计储存额(A1)" maxlength="10" onchange="computeEnter()" value="0"/>
		    		<odin:textEdit property="enterA3"  label="本年本金(A3)" maxlength="10" onchange="computeEnter()" value="0"/>
	    		</tr>
	    		<tr>
	    			<odin:textEdit property="aae080_temp"  label="基金到账日期" maxlength="8" required="true" onchange="computeAae080()"/>		
	    		</tr>
	    	</table>
	    </div>
	    <div id="div_zh">
	      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	      
		       <tr>	
		         <odin:textEdit property="lastyearmoney"  label="上年末累计储存额(A1)" maxlength="10" onchange="computeAccount()" value="0" size="8"/>		    
                 <odin:textEdit property="lastyearunitsmoney"  label="其中单位部分(U1)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>      
                         <odin:textEdit property="lastyearpersonmoney"  label="其中个人部分(P1)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>                        
			   </tr>
		       <tr>	
		         <odin:textEdit property="lastyearaccrual"  label="利息(A2)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>	
		                          <odin:textEdit property="lastyearunitsaccrual"  label="其中单位部分(U2)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>   	    
                 <odin:textEdit property="lastyearpersonaccrual"  label="其中个人部分(P2)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/> 
			   </tr>			   
		   	<tr>	
		         <odin:textEdit property="thisyearmoney"  label="本年本金(A3)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>		     
                  <odin:textEdit property="thisyearunitsmoney"  label="其中单位部分(U3)" maxlength="10" onchange="computeAccount()"  value="0" size="8"/>  
                                   <odin:textEdit property="thisyearpersonmoney"  label="其中个人部分(P3)"  maxlength="10" onchange="computeAccount()"  value="0" size="8"/>                          
			   </tr>
		   	
		       <tr>	
		         <odin:textEdit property="lateryearmoney"  label="基本养老保险基金转移个账总额(A=A1+A2+A3)" readonly="true"  value="0" size="8"/>	    
		                       <odin:textEdit property="lateryearunitsmoney"  label="单位缴费金额小计(U=U1+U2+U3)" readonly="true" value="0" size="8"/> 
                 <odin:textEdit property="lateryearpersonmoney"  label="个人缴费金额小计(P=P1+P2+P3)" readonly="true" value="0" size="8"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="aic334"  label="统筹基金转移额" required="true"   value="0" size="8"/>   
			     <odin:textEdit property="aae200"  label="视同缴费月数"  value="0" maxlength="3" required="true" onchange="check()" size="8"/>			     		       		     			   	
			  	 <odin:textEdit property="aic079"  label="本年缴费月数" maxlength="3" required="true" onchange="check()" value="0" size="8"/>	
			   </tr>			   			   		   			   
			   <tr>
 				 <odin:textEdit property="aae201"  label="截止上年末累计缴费月数" maxlength="3" required="true" onchange="check()"  value="0" size="8"/> 
			     <odin:textEdit property="lasttime"  label="缴费截止年月"     size="8"/>		    
			     <odin:textEdit property="aae080"  label="基金到账日期" maxlength="8" required="true"  size="8"/>				  
			   </tr>	
			   <tr> 
			     <odin:textEdit property="aae261"  label="98年前账户额" required="true"   value="0" size="8"/>   
 			   </tr>	 		   			   
		  </table>
	    </div>  
    </td>
</tr>
</table>

<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费工资档案(年份从小到大一行一行增加)" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountin" width="784" height="320" topBarId="btnToolBar" autoFill="false"  afteredit="changes">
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
				<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" maxLength="6" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true"/>
				<odin:gridColumn header="应缴开始时间" width="80" dataIndex="aae041" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true" />
				<odin:gridColumn header="应缴结束时间" width="80" dataIndex="aae042" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true"/>
				<odin:gridColumn header="月缴费基数" width="80" dataIndex="aae180" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="单位应缴比例" width="80" dataIndex="aaa042" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="单位划入个帐比例" width="120" dataIndex="aaa043" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="个人应缴比例" width="80" dataIndex="aaa041" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="当年记账小计" width="80" dataIndex="eac021" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="当年记账个人部分" width="120" dataIndex="eac022" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="当年记账利息小计" width="100" dataIndex="eac023" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="当年记账利息个人部分" width="120" dataIndex="eac024" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="累计储存额小计" width="100" dataIndex="eac027" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="累计储存额个人部分" width="120" dataIndex="eac028" renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="年度" width="80" dataIndex="aae001" editor="text"  />
				<odin:gridColumn header="到账日期" width="80" dataIndex="aae079" editor="text" edited="true"  isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
</odin:editgrid>

</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		document.all.saveflag.value="0";
		document.all.saveflag1.value="0";
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

