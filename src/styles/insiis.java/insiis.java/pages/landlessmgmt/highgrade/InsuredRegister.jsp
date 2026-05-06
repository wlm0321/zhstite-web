<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地城乡居保高档次登记</title>
<odin:head/>


<script type="text/javascript" src="<%=request.getContextPath()%>/js/callReportPrint.js"></script>
<script type="text/javascript" src="getUnitHighGradeStub.js"></script>
<script type="text/javascript" src="getOffsetMoneyStub.js"></script>
<script type="text/javascript" src="InsuredRegister.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>


<odin:form action="/com/insigma/siis/local/module/landlessmgmt/highgrade/SaveAction.do?method=save" method="post">

<odin:hidden property="aaz001num" />
<odin:hidden property="aac001" />
<odin:hidden property="insureItemsJson" />

<odin:hidden property="offsetMoney" />  <!-- 抵充金额 作废 --> 
<odin:hidden property="payMoney" />     <!-- 本次应缴金额 作废 -->
<odin:hidden property="totalMoney" />   <!-- 个账总金额 -->
<odin:hidden property="balanceMoney" /> <!-- 账户余额 作废-->   

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>



<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr> 
	   	  <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02'))"  value="01" onchange="filterAae160" /> 
		  <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false"/>
	   </tr>
	   <tr>
	   	  <odin:dateEdit property="aae035_str" label="变更日期" format="Ym"  readonly="false"  /> <!-- onchange="checkaae035()" -->
	   	  <odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  readonly="true"/>
	   </tr>			     		   
	</table>
</odin:groupBox>	

<odin:groupBox title="所属行政区域信息">
	<table border="0"  align="right" width="100%"  cellpadding="0" cellspacing="0" >
	   <tr>
	   	 <!-- onchange="getEab009()"  -->
		   <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" filter="(aaa102 in('330400','330402','330403','330411'))" required="true" onchange="getEab009()" />
		   <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  required="true" onchange="getEab030()"/>
		   <odin:select property="eab030" label="所属社区/村"  codeType="EAB030"  editor="false" required="true" />
		 
		   <odin:hidden property="aac003" />
		  
		   <odin:hidden property="eac001" />
		   <odin:hidden property="aae035" />
		   <odin:hidden property="aae135" />
		   <odin:hidden property="aaz289" />  <!--  征缴规则-->
		   <odin:hidden property="aic020" />  <!--  缴费基数-->
		   <odin:hidden property="aaa121"/>   <!-- 业务事件类型-->
	   </tr>
	   <tr>
		   <odin:select property="eac068" label="人员类别"  codeType="EAC068" filter="(aaa102 in('19'))" required="true"  />
		   <odin:numberEdit property="eac101" label="联系电话"  required="true" />
		   <odin:textEdit property="aae006" label="地址"  width="160" required="true" />
	   </tr>
	</table>
</odin:groupBox>		

<odin:groupBox title="单位信息">
	<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
            <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
	   </tr>			    		   			    		   
	</table>
</odin:groupBox>


<odin:groupBox title="选择档次">
	<table >
   		<tr>
   		 	<odin:select property="sfxndc" label="是否虚拟档次" editor="true"  data="['0','否'],['1','是']"  required="true" onchange="getSfxndc()" colspan="6" />
   			<td></td>
   			<td></td>	
   		</tr> 		
	</table>
</odin:groupBox>

			
<odin:groupBox  property="mygroupBox1" title="业务信息" >
	<table >
	   <odin:tabLayOut />
   		<tr>
   			<td>
   		 		<table  width="100%">
   	 	 		<odin:tabLayOut/>
   	 	 			<tr>
      					<odin:select property="eac066" label="参保身份" codeType="EAC066"  value="70" editor="false" readonly="true"/>
      					<!-- onchange="aac013change()" -->
   						<odin:select property="aac013" label="户口性质" codeType="AAC013" editor="false"  value="3" /> 
   						<odin:select property="eac148" label="居保标识" codeType="EAC148" editor="false"  value="1" readonly="true"/> 
   					</tr>
   				</table>
   			</td>	
   		</tr> 		
	</table>
</odin:groupBox>



<div id="div_aaaa"></div>
<odin:groupBoxNew contentEl="div_aaaa" property="grid3" collapsible="false"></odin:groupBoxNew>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list3" applyTo="div_aaaa"  width="770" height="220"  autoFill="true" title="" >
<odin:gridJsonDataModel>
    <odin:gridDataCol name="check"/>
    <odin:gridDataCol name="aae140" />
    <odin:gridDataCol name="aaa027" />
    <odin:gridDataCol name="eac086" />
    <odin:gridDataCol name="aac013" />
    <odin:gridDataCol name="aab033" />
    <odin:gridDataCol name="aaz159" />
    <odin:gridDataCol name="aic020" />
    <odin:gridDataCol name="aae180_upper" />
    <odin:gridDataCol name="aae180_lower" />
    <odin:gridDataCol name="ezd001" />  
    <odin:gridDataCol name="aaz289" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn header="selectall" gridName="list3"  width="30" dataIndex="check"  edited="false"  editor="checkbox" edited="true" checkBoxClick="checkJBclick"/>
    <odin:gridColumn header="险种类型" id="yes" width="120" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
    <odin:gridColumn header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
    <odin:gridColumn header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true" codeType="EAC086" edited="false"/>
    <odin:gridColumn header="用工形式" width="100" dataIndex="aac013"  editor="false" editor="select" codeType="AAC013" edited="false" hidden="true"/>
    <odin:gridColumn header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true" edited="false"/>
    <odin:gridColumn header="征收方式" dataIndex="aab033"  width="120" editor="select" codeType="AAB033" edited="false"/>
      <odin:gridColumn header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
    <odin:gridColumn header="征缴费率" width="200" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
    <odin:gridColumn header="缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
    <odin:gridColumn header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true" hidden="true"/>
    <odin:gridColumn header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
  </odin:gridColumnModel>
<odin:gridJsonData>{ data:[] }</odin:gridJsonData>    
</odin:editgrid>


</odin:form>

<script>
	Ext.onReady(function(){
		//document.all.aic020_zj.value="0";
		//odin.reSetSelectData('eab009','');
		//odin.reSetSelectData('eab030','');
		time();
		odin.setSelectValue("aac050",'01');//人员参保变更类型
		odin.setSelectValue("eac068",'1');//人员类别
		filterAae160();
		//Ext.getCmp('mygroupBox3').show();
	    document.all.aaa121.value="A20069";
		//cxjbchang();	
		
		odin.setSelectValue("eac068",'19');
		
		
	});
</script>




</odin:base>
</body>
</html>

<tags:SysCalControl/>
<tags:SysParam/>

