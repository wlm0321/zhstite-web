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
<script type="text/javascript" src="MergeEmployee.js"></script>
<script type="text/javascript" src="findPersonInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="checkEac001IsMainEac001OrNotStub.js"></script>
<script type="text/javascript" src="updateInsureStub.js"></script>
<body >
<odin:base>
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
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/mergeemployee/SaveAction.do?method=save" method="post">
<odin:groupBox title="主人员信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
	   <tr>		       
		 <odin:textEdit property="eac001_zhu"  label="社保编码" onchange="getMainPersonInfo()" required="true"/>
		 <odin:textEdit property="aac003_zhu" label="人员姓名" readonly="true"/>
		 <odin:textEdit property="aae135_zhu" label="身份证" onchange="getMainPersonInfo()"/>
	   </tr>
	</table>
</odin:groupBox>
<odin:hidden property="aac001_zhu"/>
<odin:hidden property="aac001_cong"/>
<odin:hidden property="medId"/>
<odin:hidden property="aac007"/>
</odin:form>
<odin:groupBox title="被合人员信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
	   <tr>		       
		 <odin:textEdit property="eac001_cong"  label="社保编码" required="true" onchange="getOtherPersonInfo()"/>
		 <odin:textEdit property="aac003_cong" label="人员姓名" readonly="true"/>
		 <odin:textEdit property="aae135_cong" label="身份证" onchange="getOtherPersonInfo()"/>
	   </tr>
	</table>
</odin:groupBox>
<odin:groupBox title="医疗待遇选择(选择哪个人员，他的医保待遇类别、卡就跟着哪个人员走，请慎重选择)">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>		       
	     <td><input type="checkbox" name="choose_zhu" onclick="changeMainBox()"/><font size="2">选择主人员</td>
	     <td><input type="checkbox" name="choose_cong" onclick="changeOtherBox()"/><font size="2">选择从人员</td>
	   </tr>
	</table>
</odin:groupBox>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:editgrid property="grid1" title="主人员参保缴费信息" width="784" height="270"   autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />   
	  <odin:gridDataCol name="aic020"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aic001"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="ezd001"/>
	  <odin:gridDataCol name="aab004" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" hidden="true" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="特殊属性" width="60" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态"  width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aab004"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="grid2" width="784" height="250" topBarId="myToolBar"  title="被合人员参保缴费信息"  autoFill="false">
<odin:gridJsonDataModel>
     <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />   
	  <odin:gridDataCol name="aic020"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aic001"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="ezd001"/>
	  <odin:gridDataCol name="aab004" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
     <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" hidden="true" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="特殊属性" width="60" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态"  width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aab004"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
</body>
</html>

