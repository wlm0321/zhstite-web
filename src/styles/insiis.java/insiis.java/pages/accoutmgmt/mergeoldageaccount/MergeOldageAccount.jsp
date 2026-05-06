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
<script type="text/javascript" src="MergeOldageAccount.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
</head>
<body>
<odin:base>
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
<tags:BasicEmpInfo onPersonSelected="getOldAgeInsure" onPersonCleared=""/>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">	
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="撤销更换" handler="cancelChangeMailOldAge" split="true" ></odin:buttonForToolBar> 
  <odin:buttonForToolBar text="更换合并的主从关系" handler="changeMailOldAge" split="true" isLast="true"></odin:buttonForToolBar>  
</odin:toolBar>
<odin:editgrid property="grid1" title="主养老险种" topBarId="myToolBar" width="784" height="200"   autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />  
	  <odin:gridDataCol name="aae041" /> 
	  <odin:gridDataCol name="aae042" />
	  <odin:gridDataCol name="aae031" />  
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae180"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aae200"/>
	  <odin:gridDataCol name="aae003"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="参保开始年月"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保终止年月"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费终止日期"  width="80" dataIndex="aae031" edited="false"/>
	  <odin:gridColumn  header="经办日期"  width="120" dataIndex="aae036" edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aae180" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aae200" />
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aae044"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="grid2" width="784" height="200" title="被合养老险种"  autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />  
	  <odin:gridDataCol name="aae041" /> 
	  <odin:gridDataCol name="aae042" />
	  <odin:gridDataCol name="aae031" />  
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae180"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aae200"/>
	  <odin:gridDataCol name="aae003"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="参保开始年月"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保终止年月"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费终止日期"  width="80" dataIndex="aae031" edited="false"/>
	  <odin:gridColumn  header="经办日期"  width="120" dataIndex="aae036" edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aae180" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aae200" />
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aae044"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/mergeoldageaccount/SaveAction.do?method=save" >
<odin:hidden property="aaz159_ma"/>
<odin:hidden property="aaz159_sc"/>
<odin:hidden property="aac001"/>
</odin:form>
</odin:base>
</body>
</html>

