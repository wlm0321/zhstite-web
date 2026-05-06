<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊支付金额收回</title>
<odin:head/>

<script type="text/javascript" src="SpecialPayBack.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>


<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/specialpayback/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="收回信息" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>
		   			 		<tr>
					   			<tags:BasicCorpInfoSimple  dispWidth="230"/>
			   				</tr>
		   			 		<tr>
								<odin:select property="eic023" label="收回类型" required="true"  codeType="eic023" filter="aaa105 is null" value="98"></odin:select>
								<odin:numberEdit property="eac046" label="收回金额" required="true" decimalPrecision="2" value="0"/>
								<odin:select property="aaa121" label="业务类型" required="true" codeType="AAA121" filter="aaa105='th'"/>
		   					</tr>
		   					<tr>
		   	 	 				<odin:select property="eae021" label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="交款人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   					<tr>
								<odin:textEdit property="aae013" label="备注" size="120" colspan="6" />
		   					</tr>
		   		</table>
		   	 </td>
		 </tr>
</odin:groupBox>
<odin:groupBox title="项目信息" >
<tr>
	<td>		   
		  
  <odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="项目组成" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加项目" handler="doAdd" />
			<odin:buttonForToolBar text="删除项目" handler="doCancel" isLast="true" />
</odin:toolBar>
 <odin:gridSelectColJs name="eaa050" codeType="eaa050" ></odin:gridSelectColJs> 
 <odin:editgrid property="griddata"  counting="true" grouping="true" groupCol="hz"  width="770" height="240" beforeedit="doChange1" afteredit="doChange2"  topBarId="btnToolBar" sm="checkbox"   autoFill="true">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eaa050"/>
  <odin:gridDataCol name="aae019" isLast="true"/>
  
</odin:gridDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn/>
   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
<odin:gridColumn  header="收回项目" width="100" editor="select" dataIndex="eaa050" codeType='EAA050' edited="true"/>
<odin:gridColumn  header="项目金额" dataIndex="aae019"   editor="number"  width="100" edited="true" renderer="defaultSumRender" countType="sum" decimalPrecision="2"  isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid> 
   </td>
</tr>
</odin:groupBox>

<odin:hidden property="eae003"/>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

