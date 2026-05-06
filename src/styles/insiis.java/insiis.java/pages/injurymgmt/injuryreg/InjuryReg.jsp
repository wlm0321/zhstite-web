<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤相关信息登记</title>
<odin:head/>
<script type="text/javascript" src="InjuryReg.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="checkAlreadyRegisterStub.js"></script>
<script type="text/javascript" src="checkInjuryDateStub.js"></script>
<script type="text/javascript" src="loadInjuryTimeFlagStub.js"></script>
<script type="text/javascript" src="getPersonInsuranceInfoStub.js"></script>
<script type="text/javascript" src="retrieveOweStub.js"></script>
<script type="text/javascript" src="findDayStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getPersonAccountStub.js"></script>
<script>
	function checkbox1(){
		var check1=document.getElementById("check1");
		var check2=document.getElementById("check2");
		if(check1.checked){
			//document.getElementById("check2").checked=false;
			document.getElementById("div_1").style.display="";
			//document.getElementById("div_2").style.display="none";
			if(check2.checked){
				document.all.sendflag.value="3";	
			}else{
				document.all.sendflag.value="2";
			}		
		}else{
			document.getElementById("div_1").style.display="none";
			if(check2.checked){
				document.all.sendflag.value="1";	
			}else{
				document.all.sendflag.value="0";
			}
		}
		
	}
	function checkbox2(){
		var check1=document.getElementById("check1");
		var check2=document.getElementById("check2");
		if(check2.checked){
			//document.getElementById("check1").checked=false;
			document.getElementById("div_2").style.display="";
			//document.getElementById("div_1").style.display="none";
			if(check1.checked){
				document.all.sendflag.value="3";	
			}else{
				document.all.sendflag.value="1";
			}			
		}else{
			
			document.getElementById("div_2").style.display="none";
			if(check1.checked){
				document.all.sendflag.value="2";	
			}else{
				document.all.sendflag.value="0";
			}
		}
		
	}
</script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<div>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/injuryreg/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="flag"/>
<table width="98%" align="center">

<tr><td>
<odin:groupBox title="工伤基本信息">
<table  align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
   <tr>
     <tags:BasicCorpInfoSimple selectSuccess="doChange"/> 
	 <odin:select property="eab025"  editor="false" label="行业类别" required="true" codeType="eab025"></odin:select> 
   </tr>
     <tr> 
     <odin:dateEdit property="alc020" label="工伤发生时间" required="true" onchange="alc020Change(this)" />
	   <td colspan="2"><table><tr>
	  	<odin:select property="alc020y"  width="60" codeType="hour" required="true"  onchange="alc020bChange" /><td style="font:12px">时</td>
	  	<odin:select property="alc020m"  width="60" codeType="minute" required="true" onchange="alc020bChange" /><td style="font:12px">分</td>
	 	<odin:select property="alc020s"  width="60" codeType="second" required="true"  onchange="alc020bChange" /><td style="font:12px">秒</td>
	  </tr></table></td> 
      <odin:dateEdit property="alc026" label="工伤报告日期" required="false" onchange="alc026Change(this)" /> 
   </tr>
   <tr>
   	 <odin:dateEdit property="alc019" label="工伤申请日期" required="true" onchange="alc019Change(this)"/>
       <td colspan="2"><table><tr>
	  <odin:select property="alc019y"  width="60" codeType="hour" required="true"  onchange="alc019bChange"/><td style="font:12px">时</td>
	  <odin:select property="alc019m"  width="60" codeType="minute" required="true"  onchange="alc019bChange"/><td style="font:12px">分</td>
	  <odin:select property="alc019s"  width="60" codeType="second" required="true"  onchange="alc019bChange"/><td style="font:12px">秒</td>
	  </tr></table></td>  
  	  <odin:select property="ala023" label="&nbsp&nbsp与工伤职工关系" codeType="ala023"></odin:select>
   </tr>
   <tr>
      
      <odin:select property="aca111" label="受伤时职业" codeType="aca111"  filter="aaa105 in('0')" ></odin:select>
      <odin:select property="alc021" label="伤害程度" codeType="alc021"/>
      <odin:select property="ala028" label="事故类别" codeType="ala028"/> 
   </tr>
   <tr>
		<odin:select property="elc203" label="待遇补差" codeType="ELC203"  required="false"/>
	 <odin:textEdit property="elc010"  label="事故地点" required="false" />
	 <odin:select property="elc011" label="违章指挥" codeType="elc011"/>
   </tr>
   
    <tr>   
	 <odin:textEdit property="elc022" label="事故摘要" colspan="4" size="76"/> 
	 <odin:select property="elc075" label="是否康复转入" codeType="elc075" readonly="true" required="true"></odin:select>
	 
   </tr>
    <tr>
   	  <odin:select property="elc080" label="是否老工伤" codeType="elc080" required="true"></odin:select>
   	  <odin:select property="elc201" label="是否简易程序" codeType="ELC201" required="true"></odin:select>
   	  <odin:select property="elc202" label="是否先行支付" codeType="ELC202" required="true"></odin:select>
   </tr>
   <tr>
    <odin:select property="alc027" value="1" editor="false" label="工伤类别" required="true" codeType="alc027"></odin:select> 
    <odin:select property="elc204" codeType="ELC204" label="是否位建筑工伤" required="true"></odin:select>
   	  <odin:textEdit property="aae013" label="备注"></odin:textEdit>
   </tr>
   </table>
</odin:groupBox>
</td>
</tr>
<tr><td>
<odin:groupBox title="伤害部位">
<table align="center" width="100%" cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
	 <tr>
	  <td>
	 	<table cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		   	<tr>
		    	<odin:textEdit property="alc022" label="伤害部位"  colspan="6" size="122" required="true" onchange="alc022Change()" />
		   		<td></td><td></td>
		   		<td></td><td></td>
		   	</tr>
		</table>
	  </td>
	 </tr>
		   	 
	<tr>
	   <td>
		 <table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		   	 <tr>
		   		<odin:select property="alc042" label="伤害部位1" codeType="alc042"></odin:select>
		   		<odin:select property="alc043" label="伤害部位2" codeType="alc042"/>
		   		<odin:select property="alc044" label="伤害部位3" codeType="alc042"/>
		   	 </tr>
		   	 <tr>
		   		<odin:select property="alc045" label="伤害部位4" codeType="alc042"/>
		   		<odin:select property="alc046" label="伤害部位5" codeType="alc042"/>
		   	 </tr>
		   	 <tr>
		   	    <odin:select property="ala017" label="职业病名称1" codeType="ala017"></odin:select>
		   		<odin:select property="ala029" label="职业病名称2" codeType="ala017"></odin:select>
		   	 </tr>
		   </table>
		 </td>	
	  </tr>
</table>
</odin:groupBox>
</td></tr>
<tr><td>
<odin:groupBox title="劳动关系信息">
<table align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
   <tr>
	 <odin:dateEdit property="elc401" format="Ymd" label="解除或终止劳动合同（关系）时间" onchange="alc031Change(this)"  /> 
	  <odin:dateEdit property="elc404" format="Ymd" label="参保减少时间" onchange="alc031Change(this)"  /> 
   </tr>
   <tr>
    <odin:dateEdit property="elc402" format="Ymd" label="一次性就业补助金支付时间" onchange="alc031Change(this)"  /> 
     <odin:textEdit property="elc403" label="一次性就业补助金支付金额"   /> 
   </tr>
   </table>
</odin:groupBox>
</td>
</tr>
<tr><td>
<odin:groupBox title="工伤认定信息">
<table align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
   <tr>
     <odin:select property="ala015" label="认定结论" required="true" codeType="ala015"/>   
	 <odin:dateEdit property="alc031" label="认定日期" onchange="alc031Change(this)"  /> 
   </tr>
   <tr>
	 <odin:textEdit property="alc011" label="认定书编号" required="true" value="嘉人社工伤认定〔〕号"></odin:textEdit>
   	 <odin:textEdit property="alc030" label="认定单位" ></odin:textEdit>
   </tr>
   </table>
</odin:groupBox>
</td>
</tr>

<tr><td>
<odin:groupBox title="申请鉴定（确认）事项">
<table align="center" width="100%" cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
	 <tr>
	  <td>
	 	<table cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		   	<tr>
		    	<!--<odin:textEdit property="alc052" label="伤害部位"  colspan="6" size="122" required="true" onchange="alc022Change()" />-->
		    	<odin:select property="alc052" label="申请鉴定（确认）事项" codeType="alc052" onchange="alc052Change" ></odin:select>
		    	<odin:select property="ala019" label="鉴定类别" codeType="ala019" ></odin:select>
		   	</tr>
		</table>
	  </td>
	 </tr>
		   	 
	<tr>
	   <td>
		 <table id="eee" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		   	 <tr>
		   		<odin:select property="alc180" label="申请鉴定（确认）事项1" codeType="alc052"></odin:select>
		   		<odin:select property="alc181" label="申请鉴定（确认）事项2" codeType="alc052"/>
		   	 </tr>
		   	 <tr>
		   		<odin:select property="alc182" label="申请鉴定（确认）事项3" codeType="alc052"/>
		   		<odin:select property="alc183" label="申请鉴定（确认）事项4" codeType="alc052"/>
		   	 </tr>
		   </table>
		 </td>	
	  </tr>
</table>
</odin:groupBox>
</td></tr>

<tr><td>
<odin:groupBox title="工伤鉴定信息">
<table align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut/>
   <tr>
     <!--<odin:select property="alc052" label="申请鉴定（确认）事项" codeType="alc052"></odin:select>
     -->
   </tr>
   <tr>
     <odin:select property="ala040" label="伤残等级"  codeType="ala040" required="true" onchange="alc060Change"/> 
     <odin:dateEdit property="alc034" label="伤残等级鉴定日期"  onchange="alc034Change(this)" disabled="false"/>     
   </tr>
   <tr>
   <!--
   	 <odin:textEdit property="alc035" label="伤残等级鉴定编号" ></odin:textEdit>
   	 -->
   	 <odin:textEdit property="elz001" label="伤残等级鉴定单位"></odin:textEdit>
   	 
   </tr>
   <tr>
   	 <odin:select property="alc060" label="护理等级"  codeType="alc060" required="true"/>
   	 <odin:dateEdit property="elc013" label="护理等级鉴定日期"  onchange="elc013Change(this)" />
   	 
   </tr>
   <tr>
   	<!--<odin:textEdit property="elc012" label="护理等级鉴定编号" ></odin:textEdit>-->
   	 <odin:textEdit property="elz002" label="护理等级鉴定单位"/>
   </tr>
   <tr>
    <odin:select property="aac113" label="非法用工标识" codeType="aac113"></odin:select>
    <odin:textEdit property="alc054" label="停工留薪期天数" ></odin:textEdit>
   </tr>
   <tr>
   <odin:select property="alc055" label="配置辅助器具确认结论" codeType="alc055"></odin:select>
   <odin:select property="alc059" label="康复性治疗确认结论" codeType="alc059"></odin:select>
   </tr>
   <tr>
   <odin:select property="alc062" label="工伤直接导致疾病确认结论" codeType="alc062"></odin:select>
   <odin:select property="alc063" label="旧伤复发确认结论" codeType="alc063"></odin:select>
   </tr>
   
   </table>
   </odin:groupBox></td></tr>
   

<tr><td>
<odin:groupBox title="其他">
<table  align="center" width="100%"  cellpadding="0" cellspacing="0"> 
   
   <tr>
   	
   	 <td colspan="3"><table><tr>
   	  <odin:dateEdit property="alc040" label="因工死亡时间"  onchange="alc040Change(this)" />
	  <odin:select property="alc040y"  width="60" codeType="hour" onchange="alc040cChange"/><td style="font:12px">时</td>
	  <odin:select property="alc040m"  width="60" codeType="minute" onchange="alc040cChange"/><td style="font:12px">分</td>
	  <odin:select property="alc040s"  width="60" codeType="second" onchange="alc040cChange"/><td style="font:12px">秒</td>
	  </tr></table></td> 
   	 
   </tr>
  
 </table></odin:groupBox></td></tr></table>
 <odin:groupBox title="账号信息">
<table  align="center" width="100%"  cellpadding="0" cellspacing="0"> 
  <tr>
     <td colspan="3"><table><tr>
   	 	<odin:textEdit property="aae008dw" label="发放银行(单位)" />
	 	<odin:textEdit property="aae010dw" label="银行帐号(单位)" />
	 	<odin:textEdit property="aae009dw" label="开户名(单位)" />
	  </tr></table></td> 
   </tr>
   <tr>
   	
   	 <td colspan="3"><table><tr>
   	 	<odin:select property="aae008gr" label="发放银行(个人)" codeType="aae008" />
	 	<odin:textEdit property="aae010gr" label="银行帐号(个人)" />
	 	<odin:textEdit property="aae009gr" label="开户名(个人)" />
	  </tr></table></td> 
   </tr>


 </table></odin:groupBox>

 <odin:groupBox title="通知信息"> 
	<label><input type="checkbox" id="check1" value="true" onclick="checkbox1()" />短信送达</label>
	<label><input type="checkbox" id="check2" value="true" onclick="checkbox2()"/>邮寄送达</label>
    <odin:hidden property="sendflag"/>
	<div id="div_2" style="display:none">
		<odin:textEdit property="aae007s" label="邮政编码"></odin:textEdit>
		<odin:textEdit property="addressee" label="收件人"></odin:textEdit>
		<odin:textEdit property="aae006s" label="地址" width="700"></odin:textEdit>
	</div>
   <div id="div_1" style="display:none">
        <odin:textEdit property="eac101s" label="手机"></odin:textEdit>
	    <odin:textEdit property="messagecontents" label="短信内容" width="700" ></odin:textEdit>
   </div>
<div higth="15px"/> 

</odin:groupBox>
</odin:form>
</div>
</odin:base>
</body>
</html>

