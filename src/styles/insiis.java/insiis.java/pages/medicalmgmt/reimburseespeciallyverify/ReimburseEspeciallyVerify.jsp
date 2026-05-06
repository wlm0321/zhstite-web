<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
 <title>Insert title here</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="reimburseEspeciallyVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script>
		      function doPrint()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<body>
<odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核(<U>S</U>)" handler ="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>

<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询信息">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>		       
		     <odin:dateEdit property="aae0301" label="非常规拨付开始日期" size="18" onkeydown="doTab(this)" onblur="doTime(this)" required="true"/>
		     <odin:dateEdit property="aae0311" label="非常规拨付结束日期" size="18" onkeydown="doTab(this)" onblur="doAae031(this)" required="true"/>		
			 <odin:select property="aae0441" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="16" label="医疗机构">		   
	   		 </odin:select>	
	   		 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	   		 <odin:hidden property="aaz1071"/><odin:hidden property="akb0201"/> 
		   </tr>
		   <tr>
		     <td width="200"></td>
		     <td width="200"></td>
		     <td></td>
		     <td width="40"></td>
			 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>		
	
<odin:gridSelectColJs name="aka018" codeType="aka018"/>	
<odin:hidden property="flag" />
<odin:editgrid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="778" height="280" rowDbClick="doDbClick" afteredit="calcAkb081">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="eaz024" />
	  <odin:gridDataCol name="aka018" />
	  <odin:gridDataCol name="akb020" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="eaz016" />
	  <odin:gridDataCol name="eaz020" type="float"/>
	  <odin:gridDataCol name="eaz021" type="float"/>
	  <odin:gridDataCol name="eaz022" type="float"/>
	  <odin:gridDataCol name="eaz023" type="float"/>
	  <odin:gridDataCol name="akb094" type="float" />	
	  <odin:gridDataCol name="akb081" type="float"/>  	    
	  <odin:gridDataCol name="aae194" type="float" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	  <odin:gridColumn  header="拨付ID" dataIndex="eaz024"/>
	  <odin:gridColumn  header="结算状态"dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
	  <odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="100"/>
	  <odin:gridColumn  header="机构名称" dataIndex="aae044" width="100"/>
	  <odin:gridColumn  header="定点医疗机构ID" hidden="true" dataIndex="aaz107" width="100"/>
	  <odin:gridColumn  header="拨付开始日期" dataIndex="aae030" width="100"/>
	  <odin:gridColumn  header="拨付结算日期" dataIndex="aae031" width="100"/>
	  <odin:gridColumn  header="非常规人次" dataIndex="eaz016" width="100"/>
	  <odin:gridColumn  header="非常规统筹费用" dataIndex="eaz020" width="100"/>
	  <odin:gridColumn  header="非常规已结费用" dataIndex="eaz021" width="100"/>
	  <odin:gridColumn  header="超定额费用" dataIndex="eaz022" width="100"/>
	  <odin:gridColumn  header="专家扣款" dataIndex="eaz023" width="100"/>
	  <odin:gridColumn  header="非常规应付费用" dataIndex="akb094" width="100"  />
	  <odin:gridColumn  header="实付费用"  dataIndex="akb081" width="100"  />		
	  <odin:gridColumn  header="调整金额"  dataIndex="aae194" width="100" isLast="true"/>  		    
	</odin:gridColumnModel>
	<odin:gridJsonData>
	   {data:[]}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseespeciallyverify/SaveAction.do?method=save" method="post">	
<odin:groupBox title="费用明细信息">
	<table border="0" id="tab" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="akb020" label="医疗机构编号"  readonly="true" size="12"/> 
	     <odin:textEdit property="aae044" label="医疗机构名称"  readonly="true" size="12"/>
	     <odin:textEdit property="aae030" label="结算开始时间"  readonly="true" size="12"/>
	     <odin:textEdit property="aae031" label="结算结束时间"  readonly="true" size="12"/>
	   </tr>
	   <tr>
	     <odin:textEdit property="eaz016" label="非常规人次"  readonly="true" size="12"/> 
	     <odin:textEdit property="eaz020" label="非常规统筹费用"  readonly="true" size="12"/>
	     <odin:textEdit property="eaz021" label="非常规已结费用"   readonly="true" size="12"/>
	     <odin:textEdit property="eaz022" label="超定额费用"  readonly="true" size="12"/>
	   </tr>
	   <tr>
	     <odin:textEdit property="eaz023" label="专家扣款"  readonly="true" size="12"/> 
	     <odin:textEdit property="akb094" label="非常规应付费用"  readonly="true" size="12"/>
	     <odin:textEdit property="akb081" label="实付费用"  readonly="true" size="12"/>
	     <odin:textEdit property="aae194" label="调整金额" style="color:#FF0000;background-color:EEEE00" size="12"/>
	   </tr>
	   <odin:hidden property="aaz107"/>
	   <odin:hidden property="eaz024"/>
	   <odin:hidden property="flag"/>
	 </table> 
</odin:groupBox>
</odin:form>

</odin:base>
</body>
</html>

