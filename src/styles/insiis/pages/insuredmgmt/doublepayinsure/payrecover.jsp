<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="payrecover.js"></script>
<script type="text/javascript" src="checkAac008Stub.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/doublepayinsure/RecoverSaveAction.do?method=recoverSave" method="post">

<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>		   			    		   			    		   
			</table>
</odin:groupBox>

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02','03','04'))"   required="true" 
	     onchange="filterAae160" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="" required="true" />
	  		<odin:hidden property="aaa121"/>
	  		<odin:hidden property="aac001" />
	  		<odin:hidden property="aae135" />
	  		<odin:hidden property="eac001" />
	  		<odin:hidden property="aac003" />
	  		<odin:hidden property="aab001_" />
	  		<odin:hidden property="aab004_" />
	   </tr>			     		   
	   <tr>
	   		<odin:dateEdit property="aae035" label="变更年月" format="Ym"  readonly="false" onchange="setTime()" />

	   </tr>
	</table>
</odin:groupBox>	


<odin:groupBoxNew contentEl="div_ab01" property="list1grid" collapsible="false"></odin:groupBoxNew>
<div id="div_ab01">
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:editgrid property="list" title="本人险种信息" width="784" height="130" autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="aic020" />
	  <odin:gridDataCol name="aae030" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check" editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
<odin:gridColumn   header="缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
<odin:gridColumn   header="变更时间" width="80"  dataIndex="aae030" editor="number" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</div>
<odin:groupBoxNew contentEl="div_ab02" property="list2grid" collapsible="false"></odin:groupBoxNew>
<div id="div_ab02">
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:editgrid property="list2" title="单位参保险种信息" width="784" height="230"  autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="eac086"/>
	  <odin:gridDataCol name="aae180_lower"/>
	  <odin:gridDataCol name="aae180_upper" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="selectall" gridName="list2"  width="30" dataIndex="check" editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
<odin:gridColumn   header="是否建账" width="100" dataIndex="eac086" edited="true" editor="select" codeType="EAC086"/>
<odin:gridColumn   header="基数下限" width="100" dataIndex="aae180_lower" edited="true" hidden="true"/>
<odin:gridColumn   header="基数上限" width="100" dataIndex="aae180_upper" edited="true" hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</div>
</odin:form>
<script>
	Ext.onReady(function(){
		document.all.aaa121.value="A20116";
		time();
		odin.setSelectValue("aac050",'01');
		filterAae160();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

