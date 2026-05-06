<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkcxjbStub.js"></script>
<script type="text/javascript" src="syqfcheckStub.js"></script>
<script type="text/javascript" src="checkac43Stub.js"></script>
<script type="text/javascript" src="alertretire.js"></script>
<script type="text/javascript" src="getUnitsInfoStub.js"></script>
<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="checdependantStub.js"></script>
<script type="text/javascript" src="checkYearStub.js"></script>
<script type="text/javascript" src="getAgeLimitStub.js"></script>
<script type="text/javascript" src="checkaccountStub.js"></script>
<script type="text/javascript" src="checkDoubleDownStub.js"></script>
<script type="text/javascript" src="checkTradeRepeadStub.js"></script>
<script type="text/javascript" src="lastAcountStub.js"></script>
<script type="text/javascript" src="getAgebjStub.js"></script>
<script type="text/javascript" src="getAgeYbnxStub.js"></script>
<script type="text/javascript" src="getAgeYlstStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" editor="false"    filter="(aaa102 in(08))" onchange="filterAae160()"/>  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160"  required="true" editor="false" />
				 <odin:dateEdit property="aae035_str" label="退休年月"  required="true"  format="Ym"  onchange="changeTime(this)"/>
			 		<odin:hidden property="aac003" />
				    <odin:hidden property="aae035" />
				    <odin:hidden property="aac001" />
				    <odin:hidden property="changeFlag" />
				    <odin:hidden property="aae135_" />
				    <odin:hidden property="eac001_" />
				    <odin:hidden property="aac004" />
				    <odin:hidden property="depentant" />
				    <odin:hidden property="auflag" />
				    <odin:hidden property="params" />
			   </tr>
			   <tr>
				<odin:select property="aab033" label="征收方式" required="true" codeType="AAB033" value="2" onchange="getEaa035"></odin:select>
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true" value="1"></odin:select>		
			   	<div id="d1"><odin:textEdit property="aae079" label="最后一次到账时间" readonly="true"></odin:textEdit></div>
			   </tr>
			   	<tr>
	  				
	  				<odin:hidden property="yl"/>
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="yly" label="养老年限" width="58" />
	   				<odin:textEdit property="ylm" label="&nbsp年" width="50" /><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   			    <odin:hidden property="ylst"/>
	   				<odin:textEdit property="ylsty" label="养老视同年限" width="60" onchange="changeylst()"/>
	   				<odin:textEdit property="ylstm" label="&nbsp年" width="50" onchange="changeylst()"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="yl15"/>
	   				<odin:textEdit property="yly15" label="15年前养老年限"  width="60"  onchange="changeyl15()"/>
	   				<odin:textEdit property="ylm15" label="&nbsp年"  width="50"  onchange="changeyl15()"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   			</tr>
	   			<tr>
	  				<odin:hidden property="yb"/>
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="yby" label="医保年限" width="60" onchange="changeybnx()"/>
	   				<odin:textEdit property="ybm" label="&nbsp年" width="50" onchange="changeybnx()"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				
	   				<td colspan="2"><table><tr>
	   			    <odin:hidden property="yb15"/>
	   				<odin:textEdit property="yby15" label="15年后医保年限" width="60" readonly="true"/>
	   				<odin:textEdit property="ybm15" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="bjyb"/>
	   				<odin:textEdit property="bjyby" label="需补医保年限"  width="60"  readonly="true"/>
	   				<odin:textEdit property="bjybm" label="&nbsp年"  width="50"  /><td style="font:12px">月</td>
	   				</tr></table></td>
	   			</tr>
	   			<tr>
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="yby15dj" label="15年后医保断缴年限" width="60" onchange="changeybnx()"/>
	   				<odin:textEdit property="ybm15dj" label="&nbsp年" width="50" onchange="changeybnx()"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				
	   			</tr>
				<tr>
					
					<td colspan="2"><odin:checkbox property="checked" label="是否允许退费"  disabled="true" />	</td>
					<odin:hidden property="checkyb"/>
	   				<td colspan="2"><odin:checkbox property="checkyb_s" label="是否参加医保"/></td>
				</tr>
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="险种信息" width="784" height="400"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aic001"/>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="eac070"/>   
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aac008"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="eac086"/>
  <odin:gridDataCol name="aic079"/>
  <odin:gridDataCol name="tong"/>
  <odin:gridDataCol name="aaz159" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="选择"  dataIndex="check"  gridName="ab02" editor="checkbox" width="40" edited="true"  checkBoxClick="checkBoxClick" checkBoxSelectAllClick="checkBoxAll"/>
  <odin:gridColumn  header="险种"  width="80" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="享受待遇状态" width="120" dataIndex="eac070" codeType="EAC070" edited="false" editor="select"/>
  <odin:gridColumn  header="是否建账" width="80" dataIndex="eac086"  editor="select" codeType="EAC086" edited="false" hidden="false"/>
  <odin:gridColumn  header="性别" width="120" dataIndex="aac004"  editor="select" codeType="AAC004" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员参保关系ID" width="120" hidden="true" dataIndex="aaz159" edited="false"/>
  <odin:gridColumn  header="单位内码" width="120" hidden="true" dataIndex="aaz001" edited="false"/>
  <odin:gridColumn  header="人员参保状态" width="120" dataIndex="aac008"  editor="select" codeType="AAC008" edited="false" hidden="false" />
  <odin:gridColumn  header="视同缴费月数" width="120" dataIndex="aic001"  edited="false"/>
  <odin:gridColumn  header="实际缴费月数" width="120" dataIndex="aic079"  edited="false" />
  <odin:gridColumn  header="统帐前缴费月数" width="120" dataIndex="tong"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){
//	alert(MDParam.param1);
//	if(MDParam.param1!='jubao'){
//	document.getElementById('d1').style.display='none';
//		document.all.aae079.style.visibility="hidden";
//	}
	document.all.changeFlag.value=0;
	odin.setSelectValue("aac050","08");
	var aae160;
	   odin.loadDataForSelectStore('aae160','AAE160',"08",null);
	   odin.setSelectValue("aae160","80");
	   time();
	   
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
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

