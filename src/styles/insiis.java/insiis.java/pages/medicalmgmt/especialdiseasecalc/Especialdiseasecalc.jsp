<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>非常规单病种结算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="especialdiseasecalc.js"></script>
<script type="text/javascript" src="getEspecialDiseaseStub.js"></script>
<script>
		      function doprint(){
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalc/SaveAction.do?method=save" method="post">
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="单病种结算信息">	
		<table border="0" cellpadding="0" cellspacing="0" align="center" width="100%" >
		<odin:tabLayOut/>
			<tr>
				<td colspan="2">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
				</td>
				<td>
				    <odin:select property="aae044" hideTrigger="true" displayField="value" required="true" minChars="2" onchange="getInfo" 
				    	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="20" label="定点医疗机构">		   
		  		 	</odin:select>	
	  		 	</td>
	  		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	  		 	<td align="center"><odin:button text="查询" handler ="doQuery" /></td>
	  		 	<odin:hidden property="aaz107"/>
				<odin:hidden property="akb020"/>
				<odin:hidden property="akb094"/>
			</tr>
		</table>
	</odin:groupBox>

<odin:gridSelectColJs name="eaz006" codeType="eaz006"></odin:gridSelectColJs>	
<odin:editgrid autoFill="false"  property="grid1" title="查询结果" width="768" height="230"  collapsible="false" isFirstLoadData="false" afteredit="queryExpItem1">
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="ake010" />
	  <odin:gridDataCol name="eaz006" />
	  <odin:gridDataCol name="eke043"  type="float"/>
	  <odin:gridDataCol name="eaz014"  type="float"/>
	  <odin:gridDataCol name="ekb022"  type="float"/>
	  <odin:gridDataCol name="ake030"  type="float"/>
	  <odin:gridDataCol name="akb094"  type="float" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn/>  
	  <odin:gridColumn  header="医疗机构" dataIndex="aae044" width="120"/>
	  <odin:gridColumn  header="医疗机构ID" hidden="true" dataIndex="aaz107" width="80"/>
	  <odin:gridColumn  header="结算日期" dataIndex="ake010" width="150"/>
	  <odin:gridColumn  header="单病种大类" dataIndex="eaz006" codeType="eaz006" editor="select" edited="false" width="90"/>
	  <odin:gridColumn  header="医疗机构定额" dataIndex="eke043" width="80"/>
	  <odin:gridColumn  header="单病种人次" dataIndex="eaz014"  width="80"/>
	  <odin:gridColumn  header="单病种定额" dataIndex="ekb022" editor="text" edited="true" width="80"/>
	  <odin:gridColumn  header="单病种材料费用" dataIndex="ake030" editor="text" edited="true" width="80"/>
	  <odin:gridColumn  header="应支付金额" dataIndex="akb094" isLast="true" width="80"/>
	</odin:gridColumnModel>	
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>
</td></tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

