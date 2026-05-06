<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>缴费工资调整申请</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="ContrBaseAdjApply.js"></script>
<script type="text/javascript" src="searchInsureStub.js"></script>
<script type="text/javascript" src="getInsurStub.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="loadStub.js"></script>
<script type="text/javascript" src="getCalculateStub.js"></script>
<script type="text/javascript" src="getAab019Stub.js"></script>
<script type="text/javascript" src="getEaa023Stub.js"></script>
<script type="text/javascript" src="aab001InfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/fundcollection/contrbaseadjapplyYB/SavePersonAction.do?method=savePerson" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

  <odin:groupBox title="查询条件"> 
  	<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0">
  		<tr>
  			<odin:select property="aaz001" editor="false" size="40" label="单位名称" onchange="query" required="true" invalidText="单位名称不能为空"/>

			<!-- 对应人员缴费明显（AC43）的对应费宽所属期（AAE180） -->
		<odin:dateEdit property="begin" format="Ym" label="调整起止年月"  onchange="setAae003()" />
		<td>&nbsp;&nbsp;---&nbsp;&nbsp;</td>
		<odin:dateEdit property="end" format="Ym"  	 onchange="setEnd()"/>
		</tr>	   
  	</table>
  </odin:groupBox>
  
  <odin:hidden property="aac001" />
  <odin:groupBox title="工资调整"> 
	<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	<odin:tabLayOut />
	<tr>	
		<odin:select property="eaz133" label="汇总结算方式" codeType="EAZ133"  editor="false" readonly="false" required="true" value="1"/>
		<odin:select property="aab033" editor="false" label="征收方式" codeType="AAB033" invalidText="征收方式不能为空" value="2" required="true" onchange="getEaa035"/>
		<odin:hidden property="eae013" />
		<odin:hidden property="eac156" />
		<odin:hidden property="aab001" />
		<odin:hidden property="aab004" />
		</tr>  
		<tr>		
			<odin:numberEdit property="eac084"  label="调整后缴费基数" required="true" invalidText="调整后缴费基数不能为空"  decimalPrecision="2" onchange="setEac084()"/>
		    <odin:select property="eaa035" label="缴费方式" codeType="EAA035" value="1" editor="false" readonly="true"/>
		</tr>	
		<tr>
		<td>
		</td>
			<td>
			<odin:checkbox property="checkednew" label="&nbsp;调整当前缴费基数" onclick="changeFlag1()" disabled="true"/>
			</td>
			<td>
			</td>
				<td>
			<!-- 	<div id="ss" style="display:none">   -->
					<odin:checkbox property="checked" label="&nbsp;调整历史缴费基数记录" onclick="changeFlag()" disabled="true"/>
				<!-- 		</div>  -->
			</td>
		</tr> 
     </table>
   </odin:groupBox>                   		
   <div id="div_grid1"></div>  
    <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>  

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>       
		<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
		<odin:editgrid property="ac20"  title="险种信息" width="784" height="200" beforeedit="changes" afteredit="aic020changes"
			autoFill="true" forceNoScroll="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aae140"/>
					<odin:gridDataCol name="eac066"/>
					<odin:gridDataCol name="ezd001"/>
					<odin:gridDataCol name="aaa027"/>
					<odin:gridDataCol name="aaz157"/>
					 <odin:gridDataCol name="aaz289" />  			
	   <odin:gridDataCol name="aae180_upper" /> 
	    <odin:gridDataCol name="aae180_lower" />  
					<odin:gridDataCol name="aaz159"/>
							<odin:gridDataCol name="aic020_1"/>
      				<odin:gridDataCol name="aic020" isLast="true"/>   	 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="25" dataIndex="check" gridName="ab02"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="险种类型" width="100"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
					<odin:gridColumn id="yes" header="特殊标记" width="100"
					dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
					 <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
					<odin:gridColumn   header="人员保险明细ID" width="70" dataIndex="aaz157" hidden="true" edited="false"/>
					<odin:gridColumn   header="参保关系ID" width="70" dataIndex="aaz159" hidden="true" edited="false"/>
				<odin:gridColumn id="yes" header="参保身份" width="100" dataIndex="eac066" codeType="EAC066" editor="select" edited="false" hidden="true"/>
					  <odin:gridColumn   header="征缴费率" width="300" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
				<odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true"   hidden="true"/>
 				<odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"   hidden="true"/>
			<odin:gridColumn header="缴费基数前"  width="100"  dataIndex="aic020_1" edited="false" editor="number"  />
					<odin:gridColumn header="缴费基数后"  width="100"  dataIndex="aic020" edited="true" editor="number" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
			{
		        data:[]
		    }
</odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="time" title="调整时间" width="784" height="200"
			autoFill="true" forceNoScroll="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>    	  
	  <odin:gridDataCol name="aae135" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				 <odin:gridColumn header="selectall" gridName="time"  width="5" dataIndex="check"  hidden="false" edited="true" editor="checkbox" />
			<odin:gridColumn header="应缴年月"  width="80"  dataIndex="aae003" edited="false" editor="number"  isLast="true"/>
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
	   time();
	});
</script>
</odin:base>
</body>
</html>

<tags:SysParam/>
<tags:SysCalControl/>

