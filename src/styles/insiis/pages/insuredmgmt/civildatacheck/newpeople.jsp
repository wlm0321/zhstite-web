<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保新参保</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="checkAc43Aae140Stub.js"></script>
<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
<script type="text/javascript" src="getPersonRegStub.js"></script>
<script type="text/javascript" src="newpeople.js"></script>
<script type="text/javascript" src="getJBdjcxStub.js"></script>
<script type="text/javascript" src="getJBUnitsStub.js"></script>
<script type="text/javascript" src="checkaaz001_bzdStub.js"></script>
<script type="text/javascript" src="checkPersonInsuerStub.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>


<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table><tr><td height="26" >&nbsp;</td></tr></table>

<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/civildatacheck/SaveAction.do?method=save" method="post">

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	       <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02'))"  value="01" onchange="filterAae160" />  
		   <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false"/>
	   </tr>
	   <tr>
	   	  <odin:dateEdit property="aae035_str" label="变更日期" format="Ym"  readonly="false" onchange="checkaae035()" />
	   	  <odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  readonly="true"/>
	   </tr>			     		   
	</table>
</odin:groupBox>	

<odin:groupBox title="所属行政区域信息">
	<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
	   <tr>
	   	   <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" filter="(aaa102 in('330400','330402','330403','330411'))" required="true" onchange="getEab009()" />
		   <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  required="true" onchange="getEab030()"/>
		   <odin:select property="eab030" label="所属社区/村"  codeType="EAB030"  editor="false" required="true" />
	 	   <odin:hidden property="aaz001_1" />
		   <odin:hidden property="aac003" />
		   <odin:hidden property="aac001" />
		   <odin:hidden property="eac001" />
		   <odin:hidden property="aae035" />
		   <odin:hidden property="aac054" />
		   <odin:hidden property="aic020_zj" />
		   <odin:hidden property="aaa121"/> <!--  业务日志-->
	   </tr>
	   <tr>
	   <odin:select property="eac068" label="人员类别"  codeType="EAC068"  required="true"  />
	     <odin:numberEdit property="eac101" label="联系电话"   />
	   
	      <odin:textEdit property="aae006" label="地址"  width="160" />
	     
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
			
<odin:groupBox  property="mygroupBox1" title="业务信息" >
	<table >
	    <odin:tabLayOut />
   		<tr>
   			<td>
   		 		<table  width="100%">
   	 	 		<odin:tabLayOut/>
   	 	 			<tr>
   	 	 			
      						 <odin:select property="eac066_1" label="参保身份" codeType="EAC066"  value="70" editor="false" readonly="true"/>
   						
   						  <odin:select property="hkxz" label="户口性质" codeType="AAC013" editor="false"  value="3" onchange="aac013change()"/>
   						 <odin:select property="eac148" label="居保标识" codeType="EAC148" editor="false"  value="1" readonly="true"/>
   						 
   					</tr>
   				</table>
   			</td>	
   		</tr> 	 		
	</table>
</odin:groupBox>

<div id="div_aaaa"></div>
<odin:groupBoxNew contentEl="div_aaaa" property="grid3" collapsible="false"></odin:groupBoxNew>

<div id="div_ac01"></div>
<odin:groupBoxNew contentEl="div_ac01" property="grid1" collapsible="false" title="导盘信息">
</odin:groupBoxNew>
<odin:groupBox title="导盘(盘片格式<姓名><身份证><户口性质><人员类别><缴费档次><单位编码><区><镇><村><联系方式><地址> )" >
	<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
	   </tr>			    		   
	</table>
</odin:groupBox>


<odin:groupBoxNew contentEl="personinfo" property="mygroupBox3" title="人员参保的情况" collapsible="true">
<div id="personinfo">
<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	<odin:tabLayOut />
    <tr valign="top">
       <td>
          <div id="div_ac02" ></div>
       </td>
    </tr>    
</table>
</div>
</odin:groupBoxNew>		

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac068" codeType="EAC068" ></odin:gridSelectColJs>
<odin:editgrid property="ac01" applyTo="div_ac01"  width="770" height="220"  autoFill="false"   title="" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aae135" />
	  <odin:gridDataCol name="aab301" />
	  <odin:gridDataCol name="eab009" />
	  <odin:gridDataCol name="eab030" />
	  <odin:gridDataCol name="eac101" />
	  <odin:gridDataCol name="aac009" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="aaz001" />
      <odin:gridDataCol name="aic020" />
	  <odin:gridDataCol name="eac068" />
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="error" />
	  <odin:gridDataCol name="aae006" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="ac01"  width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="名字" width="70" dataIndex="aac003"   edited="false"/>
	  <odin:gridColumn   header="身份证" width="140" dataIndex="aae135"  edited="false"/>
	  <odin:gridColumn   header="户口性质" dataIndex="aac013"  width="80"  codeType="AAC013"  editor="select" edited="false"/>
	  <odin:gridColumn   header="人员类别" dataIndex="eac068"  width="70"  codeType="EAC068"  editor="select" edited="false"/>
	  <odin:gridColumn   header="缴费档次" width="140" dataIndex="aaz289" codeType="AAZ289" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="单位编码" width="70" dataIndex="aab001"  edited="false"/>
 	  <odin:gridColumn   header="所属行政区" dataIndex="aab301"  width="120"  codeType="AAB301"  editor="select" edited="false"/>
      <odin:gridColumn   header="镇/街道" width="90" dataIndex="eab009"   codeType="EAB009"  editor="select" edited="false"/>
	  <odin:gridColumn   header="社区/村" width="80" dataIndex="eab030"  codeType="EAB030"  editor="select"    edited="false" /> 
	  <odin:gridColumn   header="联系方式" width="80" dataIndex="eac101"   edited="true" />
 	  <odin:gridColumn   header="地址" width="120" dataIndex="aae006"  edited="true"   />
 	  <odin:gridColumn   header="错误信息" width="200" dataIndex="error"  edited="true"   isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>{ data:[]}</odin:gridJsonData>		
</odin:editgrid>	


<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list3" applyTo="div_aaaa"  width="770" height="220" afteredit="aftercheckAic020" autoFill="false"   title="" >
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
  	  <odin:gridColumn header="selectall" gridName="list3"  width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="120" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true" codeType="EAC086" edited="false"/>
	  <odin:gridColumn   header="用工形式" width="100" dataIndex="aac013"  editor="false" editor="select" codeType="AAC013" edited="false" hidden="true"/>
 	  <odin:gridColumn  	 header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true" edited="false"/>
 	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="120" editor="select" codeType="AAB033" edited="false"/>
      <odin:gridColumn   header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="征缴费率" width="200" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
 	  <odin:gridColumn   header="缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
	  <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true" hidden="true"/>
 	  <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>{ data:[] }
</odin:gridJsonData>		
</odin:editgrid>	
		


<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list" applyTo="div_ac02" width="784" height="220"  autoFill="false" title="" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="flag" type="int" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aic001" />
	  <odin:gridDataCol name="aac033" />
	  <odin:gridDataCol name="aae206" />
	  <odin:gridDataCol name="eac070" />
	  <odin:gridDataCol name="aac008" />
	  <odin:gridDataCol name="aab050" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aaz001" />
	  <odin:gridDataCol name="aaz159" />
	  <odin:gridDataCol name="aac001" />
	  <odin:gridDataCol name="aac013" />	
	  <odin:gridDataCol name="aaz289" />  	 
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aic020" />  	     	  	  
	  <odin:gridDataCol name="aac031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check"  hidden="true" editor="checkbox" edited="false"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="90" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="在保标志位" width="50" dataIndex="flag" hidden="true" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
	  <odin:gridColumn   header="开始日期" width="90" dataIndex="aae030" editor="date" hidden="true" format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="视同缴费月数" width="90" dataIndex="aic001"  hidden="true" edited="false" required="true"/>
	  <odin:gridColumn   header="首次参保日期" width="90" dataIndex="aac033"  hidden="true" editor="date"  format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="账户建立年月" width="90" dataIndex="aae206"  hidden="true" edited="false"/>
	  <odin:gridColumn   header="享受待遇状态" width="90" dataIndex="eac070"   editor="select" codeType="EAC070" edited="false"/>
	  <odin:gridColumn   header="人员参保状态" width="90" dataIndex="aac008" editor="select" codeType="AAC008" edited="false" />
	  <odin:gridColumn   header="参保日期" width="90" dataIndex="aab050" editor="date" hidden="true" edited="false" format="Y-m-d"/>
	  <odin:gridColumn   header="特殊标志" width="70" dataIndex="ezd001"   editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="false"/>
	  <odin:gridColumn  	 header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true" edited="false"/>
	  <odin:gridColumn   header="用工形式" width="70" dataIndex="aac013"  editor="select" codeType="AAC013" edited="false" hidden="true"/>
	  <odin:gridColumn   header="征缴规则参数类别" width="90" dataIndex="aaz289"  hidden="true" editor="select" codeType="AAZ289" edited="false"/> 
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="70" editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn   header="缴费基数" width="70" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn   header="缴费状态" width="70" dataIndex="aac031" editor="select" codeType="AAC031" edited="false" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>{ data:[]}</odin:gridJsonData>		
</odin:editgrid>


</odin:form>
<script>
	Ext.onReady(function(){
		document.all.aic020_zj.value="0";
		odin.reSetSelectData('eab009','');
		odin.reSetSelectData('eab030','');	
		time();
		odin.setSelectValue("aac050",'01');
		odin.setSelectValue("eac068",'1');
		filterAae160();
		Ext.getCmp('mygroupBox3').show();
        document.all.aaa121.value="A20069";
		cxjbchang();	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

