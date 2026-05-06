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
<script type="text/javascript" src="TerminateReg.js"></script>
<script type="text/javascript" src="getPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="getEab001KeyAndValueStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getCollectArrearageStub.js"></script>
<script type="text/javascript" src="getChargeNeedBackDetailsStub.js"></script>
<script type="text/javascript" src="getPersonChangeStateStub.js"></script>
<script type="text/javascript" src="getPersonnelTerminateInsuranceInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getTerminateEab001KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkPersonIsRetireOrNotStub.js"></script>
<script type="text/javascript" src="isInHospitalInfoStub.js"></script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInsureInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/terminatereg/SaveAction.do?method=save" method="post">

<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" />  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160"  required="true"/>
				 <odin:dateEdit property="aae035" label="缴费截止日期"  required="true" onchange="changeAae035(this)"/>
			   </tr>	
			   <tr>
			     <odin:select property="eab001" label="单位编号"  onchange="getAae044"/>  
				 <odin:textEdit property="aae044" label="单位名称"    readonly="true" />
				 <td><odin:checkbox label="退费" property="checkflag" onclick="changeCheck()"/></td>
				 <td><odin:checkbox label="是否单险种减少" property="insrueflag" onclick="insrueDelete()" /></td>
				 <odin:hidden property="aac001" />
				 <odin:hidden property="aaz001" />
				 <odin:hidden property="eac001" />
				 <odin:hidden property="aac003" />
				 <odin:hidden property="qianfei" />
				 <odin:hidden property="check" value="false"/>
			   </tr>	
			   <tr>
			     <odin:textEdit property="aae013" colspan="6" size="" label="变动备注"/>  
			   </tr>	   		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>


<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="险种信息" width="784" height="230"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="aae030"/>   
  <odin:gridDataCol name="aae180"/>
  <odin:gridDataCol name="aaz157"/>
  <odin:gridDataCol name="aae044"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aab033"/>
  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="选择"   dataIndex="check"   editor="checkbox" width="40" edited="false" />
  <odin:gridColumn  header="险种"  width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="参保时间" width="100" dataIndex="aae030" edited="false"/>
  <odin:gridColumn  header="缴费基数" width="100"  dataIndex="aae180" edited="false"/>
  <odin:gridColumn  header="险种明细ID" width="100" hidden="true" dataIndex="aaz157" edited="false"/>
  <odin:gridColumn  header="参保单位" width="120" dataIndex="aae044" edited="false"/>
  <odin:gridColumn  header="组织ID" width="80" dataIndex="aaz001" hidden="true" edited="false"/>
  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033"  editor="select" edited="false"/>
  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" editor="select" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:editgrid  property="grid3"  title="退费信息" counting="true" grouping="true" groupCol="year" autoFill="false"  width="784" height="300" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	  	<odin:gridDataCol name="aae180"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>
	  	<odin:gridDataCol name="eac002"/>	  	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" hidden="true" width="80"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="80"/>
		<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="80"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="80"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aae180" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="130" editor="select" codeType="EAC002" edited="false"/>
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="70" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账年月" dataIndex="aae079" width="100" isLast="true"/>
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
	    if(MDParam.param1=="terminate1"){
	       var filter="aaa102 in (22,23,24)";
	       var filter2="(aaa102>220 and aaa102<230)  or aaa102=261 or aaa102 = 151 or aaa102 = 161";
	       odin.loadDataForSelectStore('aac050','AAC050',null,filter);
	       odin.loadDataForSelectStore('aae160','AAE160',null,filter2);
	    }
	    if(MDParam.param1=="terminate2"){
	       var filter="aaa102 =21";
	       var filter2="(aaa102>210 and aaa102<220) or aaa102=261 or aaa102 = 151 or aaa102 = 161";
	       odin.loadDataForSelectStore('aac050','AAC050',null,filter);
	       odin.loadDataForSelectStore('aae160','AAE160',null,filter2);
	    }
	    odin.setSelectValue("aac050",MDParam.param2);
	    insertAae035();	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

