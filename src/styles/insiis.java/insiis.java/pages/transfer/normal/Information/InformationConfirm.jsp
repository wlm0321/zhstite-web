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
<script type="text/javascript" src="InformationConfirm.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script type="text/javascript" src="getAaa027Stub.js"></script>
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

<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004f" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140f" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aic113f" codeType="AIC113" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae173f" codeType="AAE173" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae473f" codeType="AAE473" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac028f" codeType="AAC028" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="list2" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar"
			width="800" height="150" pageSize="50" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz341f" />
		<odin:gridDataCol name="aab301f" />
		<odin:gridDataCol name="aab299f" />
		<odin:gridDataCol name="aae270f" />
		<odin:gridDataCol name="aae405f" />
		<odin:gridDataCol name="aae140f" />
		<odin:gridDataCol name="aic113f" />
		<odin:gridDataCol name="aae173f" />
		<odin:gridDataCol name="aae473f" />
		<odin:gridDataCol name="aac028f" />
		<odin:gridDataCol name="aac001f" />
		<odin:gridDataCol name="aac003f" />
		<odin:gridDataCol name="aac004f" />
		<odin:gridDataCol name="aac006f" />
		<odin:gridDataCol name="aac002f" />
		<odin:gridDataCol name="aac010f" />
		<odin:gridDataCol name="aab004f" />
		<odin:gridDataCol name="aac007f" />
		<odin:gridDataCol name="aab305f" />
		<odin:gridDataCol name="aac049f" />
		<odin:gridDataCol name="aac032f" />
		<odin:gridDataCol name="aae030f" />
		<odin:gridDataCol name="aae031f" />
		<odin:gridDataCol name="aae201f" />
		<odin:gridDataCol name="aae035f" />
		<odin:gridDataCol name="aae011f" />
		<odin:gridDataCol name="aae036f" />
		<odin:gridDataCol name="aic093f" />
		<odin:gridDataCol name="aic089f" />
		<odin:gridDataCol name="aic082f" />
		<odin:gridDataCol name="aic083f" />
		<odin:gridDataCol name="aic084f" />
		<odin:gridDataCol name="aic102f" />
		<odin:gridDataCol name="aad019f" />
		<odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="选择" dataIndex="isselect" checkBoxClick="setInfo" editor="checkbox" edited="true"/>
		<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"/>
		<odin:gridColumn  header="转出地行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="转入地行转去化代码" dataIndex="aab299f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="联系函编号" dataIndex="aae270f" width="80"/>
		<odin:gridColumn  header="信息表编号" dataIndex="aae405f" width="80"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140f" editor="select" codeType="AAE140" width="80"/>
		<odin:gridColumn  header="养老保险转移制度方向" dataIndex="aic113f" editor="select" codeType="AIC113" width="80"/>	
		<odin:gridColumn  header="转移类型" dataIndex="aae173f" editor="select" codeType="AAE173" width="80"/>
		<odin:gridColumn  header="转移账户类别" dataIndex="aae473f" editor="select" codeType="AAE473" width="80"/>
		<odin:gridColumn  header="农民工编号" dataIndex="aac028f" editor="select" codeType="AAC028" width="80"/>
		<odin:gridColumn  header="原个人编码" dataIndex="aac001f" width="80"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003f" width="80"/>
		<odin:gridColumn  header="性别" dataIndex="aac004f" editor="select" codeType="AAC004" width="80"/>
		<odin:gridColumn  header="出生日期" dataIndex="aac006f" width="80"/>
		<odin:gridColumn  header="户籍所在地" dataIndex="aac010f" width="80"/>
		<odin:gridColumn  header="转出单位名称" dataIndex="aab004f" width="80"/>
		<odin:gridColumn  header="参加工作时间" dataIndex="aac007f" width="80"/>
		<odin:gridColumn  header="首次参保地实行个人缴费时间" dataIndex="aab305f" width="80"/>
		<odin:gridColumn  header="本人首次缴费时间" dataIndex="aac049f" width="80"/>
		<odin:gridColumn  header="本人建立个人账户时间" dataIndex="aac032f" width="80"/>
		<odin:gridColumn  header="在本地缴费起始时间" dataIndex="aae030f" width="80"/>
		<odin:gridColumn  header="在本地缴费终止时间" dataIndex="aae031f" width="80"/>
		<odin:gridColumn  header="在本地实际缴费月数" dataIndex="aae201f" width="80"/>
		<odin:gridColumn  header="转移日期" dataIndex="aae035f" width="80"/>
		<odin:gridColumn  header="经办人" dataIndex="aae011f" width="80"/>
		<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
		<odin:gridColumn  header="98年前个人缴费累计储存额" dataIndex="aic093f" width="80"/>
		<odin:gridColumn  header="98年后至今个人账户累计储存额" dataIndex="aic089f" width="80"/>
		<odin:gridColumn  header="调转当年记入个人账户本金" dataIndex="aic082f" width="80"/>
		<odin:gridColumn  header="个人账户基金转移额" dataIndex="aic083f" width="80"/>
		<odin:gridColumn  header="统筹基金转移额" dataIndex="aic084f" width="80"/>
		<odin:gridColumn  header="转移基金额" dataIndex="aic102f" width="80"/>
		<odin:gridColumn  header="基金划转银行票据" dataIndex="aad019f" width="80"/>
		<odin:gridColumn  header="备注" dataIndex="aae013f" width="80" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>
</odin:gridWithPagingTool>

<odin:form action="/com/insigma/siis/local/module/transfer/Information/Save1Action.do?method=save1" >
<table width="100%" >  
<tr>
	<td>
		<odin:groupBox title="转入信息"> 
		<!--<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				  	<tr>			  		    		   			    		   
						<odin:select property="aae140" label="险种"  editor="false" codeType="AAE140"  value='10' readonly="true"/>  
					</tr>
		</table>
		--><table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540"  required="true" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
		</table>
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071"  value="1" filter="(aaa102 in ('0','1','4','6'))" required="true" onchange="eac071alert"/>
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
			     <odin:hidden property="checked"/>
			     <odin:hidden property="aaa027_1"/>
			       <odin:hidden property="saveflag"/>
			        <odin:hidden property="saveflag1"/>
			     <odin:hidden property="flagcheck"/>
			   </tr>
			   <tr>
			   		<odin:select property="aae473" label="转移账户类别" codeType="AAE473"></odin:select>	
			   		<odin:select property="aae140" label="险种"  editor="false" codeType="AAE140"  value='10' readonly="true"/>  
			   </tr>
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
		    		<odin:textEdit property="enterA11"  label="98到上年末累计储存额(A1)" maxlength="10" onchange="computeEnter()" value="0"/>
		    		<odin:textEdit property="enterA3"  label="本年本金(A3)" maxlength="10" onchange="computeEnter()" value="0"/>
	    		</tr>
	    		<tr>
	    			<odin:textEdit property="aae080_temp"  label="基金到账日期" maxlength="8" required="true" onchange="computeAae080()" /><!--onchange="computeAae080()"/>		
	    		--></tr>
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
<odin:editgrid property="list1" width="784" height="320" topBarId="btnToolBar" autoFill="false"  afteredit="changes">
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
				<odin:gridDataCol name="aae001" />
				<odin:gridDataCol name="aae079" isLast="true" />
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
//	Ext.onReady(function(){
//		document.all.saveflag.value="0";
//			document.all.saveflag1.value="0";
//	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
//	    var aac001=document.all.aac001.value;
//	    if(aac001!="null"&&aac001!=""){
//			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
//			                   {'personId':aac001},
//			                   intelligentSearch_setPersonDetails,
//			                   null);
//	    }	
//	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

