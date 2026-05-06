<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>活动费查询</title>
<odin:head/>
<script type="text/javascript" src="RetireactivefeeSearch.js"></script>
<script type="text/javascript" src="findInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	   <table>
			<tr>
				 <td height="26" >&nbsp;</td>
			</tr>
       </table>      
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text=""/>
			<odin:fill/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery"   isLast="true" iconCls="iconToolBarBtnQuery" />			
		</odin:toolBar>
			<table>
								<tr >								
										<tags:BasicCorpInfoSimple required="true"  /> 
										<odin:textEdit property="aae001" label="年度"  required="true" />							 		 
								</tr>							
			</table>
<table width="100%" align="center" >
<odin:gridSelectColJs name="aac004" codeType="aac004" />
<odin:gridSelectColJs name="aic161" codeType="aic161" />

<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" forceNoScroll="true"   counting="true" grouping="true" groupCol="hz" width="775" height="440"  >
		<odin:gridDataModel >
				  <odin:gridDataCol name="hz" />	
			  	<odin:gridDataCol name="aac003"/>
  				<odin:gridDataCol name="aac004" />
  				<odin:gridDataCol name="aae135" />
  				<odin:gridDataCol name="aic162" />
  				<odin:gridDataCol name="aic161" />
				 <odin:gridDataCol name="aae019"  isLast="true"/> 
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				 <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				 <odin:gridColumn  header="姓名" width="50" editor="text" dataIndex="aac003" edited="false"/>
				 <odin:gridColumn  header="性别" width="30" editor="text" dataIndex="aac004" edited="false"   editor="select"  />
				 <odin:gridColumn  header="身份证" width="100" editor="text" dataIndex="aae135" edited="false"/>
				<odin:gridColumn  header="退休类别" width="80" editor="text" dataIndex="aic161" edited="false"     editor="select"     />
				<odin:gridColumn  header="退休时间" width="80" editor="text" edited="false" dataIndex="aic162"  />
				<odin:gridColumn  header="金额" dataIndex="aae019" isLast="true"  editor="number"  width="100" edited="true" renderer="defaultSumRender" countType="sum" decimalPrecision="2"/>  							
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

