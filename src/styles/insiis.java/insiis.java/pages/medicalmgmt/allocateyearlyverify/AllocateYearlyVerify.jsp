<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
 
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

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
<script type="text/javascript" src="allocateYearlyVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核通过(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)" handler="unSave" iconCls="iconToolBarBtnSave"/>
    <odin:buttonForToolBar  text="打印(<U>Q</U>)"  handler="allprint" iconCls="iconToolBarBtnSave"/>
	
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<table width="98%" align="center">
<tr><td>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询信息">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>		       
		     <odin:dateEdit property="aae0301" label="月结算经办开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="20" />
		     <odin:dateEdit property="aae0311" label="月结算经办结束日期" size="20"  onkeydown="doTab(this)" onblur="doAae031(this)" />	
	   		</tr>   	  
		   <tr>
  <td colspan="2">
    <table>
     <td width="66"></td>
     <odin:select property="aae0441" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="&nbsp&nbsp&nbsp&nbsp定点医疗机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>	
 	 <odin:hidden property="aaz1071" />
   </table>
    </td>
  <odin:select property="aka0181" codeType="aka018" label="年结算状态"  filter="aaa102 in (1,3)" value="1" size="20"/> 			    					
	 <td > </td>
   </tr>
   <tr>
       <odin:select property="ekf004" codeType="ekf004" label="&nbsp&nbsp&nbsp&nbsp管理员" disabled="false"  size="20"   ></odin:select>  
   <td></td>
    <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>


<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eaz002" codeType="eaz002">
</odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" title="定点医疗机构年结算信息" width="778" height="300" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
	<odin:gridDataCol name="ekz002" />
	<odin:gridDataCol name="aka018" />
	<odin:gridDataCol name="akb020" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="aaz107" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="ekb011" />
	<odin:gridDataCol name="akb094" />
    <odin:gridDataCol name="ekz002" />
  	<odin:gridDataCol name="akc264" type="float"  />
  	<odin:gridDataCol name="stop" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="年结算ID" dataIndex="ekz002" hidden="true" width="80"/>
	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
	<odin:gridColumn  header="医疗机构编码" dataIndex="akb020" width="80"/>
	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="100"/>
	<odin:gridColumn  header="医疗机构ID" dataIndex="aaz107" hidden="true"/>
	<odin:gridColumn  header="经办开始日期" dataIndex="aae030" width="80"/>
	<odin:gridColumn  header="经办结束日期" dataIndex="aae031" width="80"/>
	<odin:gridColumn  header="年度累计应付总额" dataIndex="akb094" editor="number" edited="false" width="80"/>
	<odin:gridColumn  header="是否已结算" dataIndex="ekz002" hidden="true"/>
	<odin:gridColumn  header="实付总额" dataIndex="akc264" width="80" editor="number"   />
	<odin:gridColumn  header="考核应付金额" dataIndex="ekb011" editor="number" width="80"/>
  	<odin:gridColumn  header="各月结算明细" dataIndex="stop" width="60" renderer="openTo" isLast="true" width="100"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocateyearlyverify/SaveAction.do?method=save" method="post">	
<odin:groupBox title="费用明细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="akb020" label="医疗机构编号"  readonly="true" size="12"/> 
	     <odin:textEdit property="aae044" label="机构名称"  readonly="true" size="12"/>
	     <odin:textEdit property="aae030" label="结算开始时间"  readonly="true" size="12"/>
	     <odin:textEdit property="aae031" label="结算结束时间"  readonly="true" size="12"/>
	   </tr>
	   <tr>
	     <odin:textEdit property="akb094" label="年度累计应付总额"  readonly="true" size="12"/>
	     <odin:textEdit property="ekb011" label="考核金额"  onchange="ekb011change(this)" size="12"/> 
	     <odin:textEdit property="akc264" label="实付总额"  readonly="true" size="12"/>
	   </tr>
	   <tr>
	     <odin:hidden property="aaz107" />	
	     <odin:hidden property="aka018" />	
	     <odin:hidden property="ekz002" />	
	     <odin:hidden property="akb0941" />	
	     <odin:hidden property="flag"/>	 
	   </tr>			   
	 </table> 
</odin:groupBox>
</odin:form>
   </td>
</tr>	
</table>
<script>
	Ext.onReady(function(){	
		var date=SysParam.sysdate;
		document.all.aae0311.value=date.format("Y-m-d");
		date.setDate(date.getDate()-30);
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
		document.all.aae0301.value=date.getFullYear()+"-"+mm+"-"+dd;	
	 	document.all.aaz107.value= '33040032001';	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

