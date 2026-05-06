<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>活动费查询</title>
<odin:head/>
<script type="text/javascript" src="RetireactivefeeorgSearch.js"></script>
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
										<tags:BasicCorpInfoSimple  /> 
										<odin:textEdit property="aae001" label="年度"  required="true" />							 		 
								</tr>							
			</table>
<table width="100%" align="center" >

<odin:gridSelectColJs name="eib001" codeType="eib001" ></odin:gridSelectColJs>  

<tr>
	<td>					
	<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"   isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="380"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="zgy" />	

				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />				
				<odin:gridDataCol name="aae001" />
			  	<odin:gridDataCol name="eib001" />
			  	<odin:gridDataCol name="eic009" />
			  	<odin:gridDataCol name="eac046" />
			  	<odin:gridDataCol name="eib001" />
			  	<odin:gridDataCol name="aae133" />
			  	<odin:gridDataCol name="aae136" />
			  	<odin:gridDataCol name="aae013" />
			  	<odin:gridDataCol name="aae011"  />
				<odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>

				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
				<odin:gridColumn  header="年度" dataIndex="aae001" width="60"/>
				<odin:gridColumn  header="领取项目" dataIndex="eib001" editor="select" width="100"/>
				<odin:gridColumn  header="领取人数" dataIndex="eic009"   width="60"/>
				<odin:gridColumn  header="领取金额" dataIndex="eac046"  width="60"/>
				<odin:gridColumn  header="领取时间" dataIndex="eib002"  width="100"/>
				<odin:gridColumn  header="领取人姓名" dataIndex="aae133"   width="80"/>
				<odin:gridColumn  header="领取人证件号码" dataIndex="aae136"   width="160"/>
				<odin:gridColumn  header="备注" dataIndex="aae013"  width="100"/>
				<odin:gridColumn  header="经办人" dataIndex="aae011"   width="100"/>
				<odin:gridColumn  header="经办时间" dataIndex="aae036"  width="100" isLast="true"/>				
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</td>
</tr>	
</table>	
</odin:base>
</body>
</html>
<tags:SysCalControl/>

