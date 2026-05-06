<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老金发放明细单</title>
<odin:head/>
<script type="text/javascript" src="BenefitDetails.js"></script>
<script type="text/javascript" src="checkpersonStub.js"></script>
<script type="text/javascript" src="findInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>

	<odin:buttonForToolBar   text="查询(<U>C</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="打印(<U>S</U>)" handler="print" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
   		<odin:groupBox title="人员信息">
   			<table align="center" width="100%">
   			   <odin:tabLayOut/> 
			    <tr>       
			       <odin:dateEdit property="aac007" label="查询时间" format='Y-m' />		      	
			   	</tr>
			</table>
		</odin:groupBox>


<table width="100%" align="center" >

<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" forceNoScroll="true"   counting="true" grouping="true" groupCol="hz" width="775" height="340"  >
		<odin:gridDataModel >
				  <odin:gridDataCol name="hz" />	
			  	<odin:gridDataCol name="aaa036"/>
  				<odin:gridDataCol name="aaa037" />
				  <odin:gridDataCol name="aae019"  isLast="true"/> 
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				 <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="项目编码" width="150" editor="text" dataIndex="aaa036" edited="false"/>
				<odin:gridColumn  header="养老金项目" width="150" editor="text" edited="false" dataIndex="aaa037" />
				<odin:gridColumn  header="项目金额" dataIndex="aae019" isLast="true"  editor="number"  width="100" edited="true" renderer="defaultSumRender" countType="sum" decimalPrecision="2"/>  							
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>	

</odin:base>
</body>
</html>
<tags:SysCalControl/>

