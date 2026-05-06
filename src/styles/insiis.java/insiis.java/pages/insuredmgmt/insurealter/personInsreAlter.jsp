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
<script type="text/javascript" src="personInsureAlter.js"></script>
<script type="text/javascript" src="checkPersonIsRetireOrNotStub.js"></script>
<script type="text/javascript" src="getUnitsInfoStub.js"></script>
<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="checkUnitsInsureStatetwoStub.js"></script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>

<odin:form action="/com/insigma/siis/local/module/insuredmgmt/insurealter/AlterSaveAction.do?method=AlterSave" method="post">

<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0" >
			   <odin:tabLayOut/>
			   <tr>
			     <odin:select property="aab004" label="单位名称"  editor="false"  onchange="findunitInsureInfo()"/>  
			     <td>
			     </td>
			     <td>
			     </td>
			     <td>
			     </td>
			     <td>
			     </td>
			     <odin:hidden property="aaz001" />
				 <odin:hidden property="eac001" />
				 <odin:hidden property="aac003" />
				 <odin:hidden property="aae135" />
				 <odin:hidden property="aac001" />
			   </tr>	
			  </table>
		</odin:groupBox>		
     </td>
 	 </tr>
		 <tr valign="top">
         <td>
			<odin:groupBox title="业务信息">
				<table border="0" id="yw" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />
				   <tr>
				     <odin:select property="aac050" label="变动类型" codeType="AAC050" value="29" filter="(aaa102 in('29'))" required="true"  />  
					 <odin:select property="aae160" label="变动原因"    codeType="AAE160" filter="(aaa102 in('95','96','97','98','99'))" value="98"   required="true"/>
					 <odin:dateEdit property="aae035" label="变动日期"    readonly="true" />
				   </tr>	
				      <tr>
				     <odin:select property="eac070" label="人员状态"  editor="false"  codeType="EAC070" value="0" filter="(aaa102 in('0','2'))" readonly="false" value="0"/>				   </tr>    		   
				</table>
			</odin:groupBox>
        </td>
        </tr>
</table>

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:toolBar  property="gridToolBar">
  	 <odin:fill></odin:fill>
  	 <odin:separator/>
  	<odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove"    cls="x-btn-text-icon"  tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
	<odin:separator/>
	<odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true"   cls="x-btn-text-icon"  tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>
</odin:toolBar>  
<odin:editgrid property="list1"  filterFunc="doFilterCheck" autoFill="true" forceNoScroll="true" topBarId="gridToolBar" width="784" height="250"  autoFill="false"  title="人员目前参保的险种" >
	<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="aaz159" />
	  <odin:gridDataCol name="aaz157" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="选择" width="40" gridName="list1" dataIndex="check" edited="false" checkBoxClick="checkBoxClick" editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  
editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  
editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 
editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false"
editor="select" codeType="AAZ289" edited="false" />
<odin:gridColumn  header="险种明细ID" width="100" hidden="true" dataIndex="aaz157" edited="false"/>
<odin:gridColumn  header="人员参保关系ID" width="100" hidden="true" dataIndex="aaz159" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>


<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list2"  width="784" height="250"  autoFill="false"  title="单位目前参保的险种" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check2"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="选择" width="40" dataIndex="check2"  editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  
editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  
editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 
editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false"
editor="select" codeType="AAZ289" edited="false"  isLast="true"/>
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
       time();
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

