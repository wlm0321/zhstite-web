<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@page import="com.insigma.siis.local.util.SysCal"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇批量调整</title>
<odin:head/>

<script type="text/javascript" src="BenefitGovBonusBatchAdjust.js"></script>
<script type="text/javascript" src="loadPersonInfoStub.js"></script>


<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<% String aae002 = new SysCal().getPyym().toString(); 
%>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitgovbonusbatchadjust/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>C</U>)" handler="query" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>


<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
				<tr>
					<odin:dateEdit property="aae002" label="发放年月" format="Ym"  value="<%=aae002%>" />
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>



</table>

		<odin:gridSelectColJs name="eic090" codeType="eic090" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic091" codeType="eic091" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic092" codeType="eic092" ></odin:gridSelectColJs> 
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
		 		<odin:gridDataCol name="aac001" />
		 		<odin:gridDataCol name="aaz001" />
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="eae007" />
			  	<odin:gridDataCol name="eic090" />
			  	<odin:gridDataCol name="eic091" />
			  	<odin:gridDataCol name="eic092" />
			  	<odin:gridDataCol name="nzbtbz" />
			  	<odin:gridDataCol name="nzbtyf" />
			  	<odin:gridDataCol name="nzbtje" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn/>
		 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
		 		<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="40" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="退休时间" dataIndex="aic162" width="80"/>
				<odin:gridColumn  header="待遇开始时间" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="行政职务" dataIndex="eic090" editor="select" codeType="EIC090" width="60"/>
				<odin:gridColumn  header="技术职称" dataIndex="eic091" editor="select" codeType="EIC091" width="60"/>
				<odin:gridColumn  header="技术等级" dataIndex="eic092" editor="select" codeType="EIC092" width="60"/>
				<odin:gridColumn  header="标准" dataIndex="nzbtbz" width="60"/>
				<odin:gridColumn  header="月数" dataIndex="nzbtyf" width="40"/>
				<odin:gridColumn  header="金额" dataIndex="nzbtje" width="80"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
		       		data:[]
		   		}
			</odin:gridJsonData>		
		</odin:gridWithPagingTool>
		


	<iframe id="downloadURL" height="0" width="0" src=""></iframe>	
	<odin:hidden property="saveData"/>					
	<odin:hidden property="itemsData"/>
</odin:form>
</odin:base>
</body>
</html>

