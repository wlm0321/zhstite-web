<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本档案信息查询</title>
<odin:head/>

<script type="text/javascript" src="RetireGovBasicInfoQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="查询" handler="doQuery1"/>
</odin:toolBar>

<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="98%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态" value="0"/>
				</tr>
				<tr>					
					<odin:select property="eic037" codeType="EIC037" label="待遇发放状态" value=""/>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<odin:hidden property="aac001"/>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaz289" codeType="aaz289" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab030" codeType="eab030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac048" codeType="eac048" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac014" codeType="aac014" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac015" codeType="aac015" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa154" codeType="aaa154" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="eic024" codeType="eic024" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic025" codeType="eic025" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic035" codeType="eic035" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic036" codeType="eic036" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac020" codeType="aac020" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa152" codeType="aaa152" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac152" codeType="eac152" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae035" codeType="eae035" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic090" codeType="eic090" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic091" codeType="eic091" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic092" codeType="eic092" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic073" codeType="eic073" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic037" codeType="eic037" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic033" codeType="eic033" ></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />				
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac006" />
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aic161" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="aae008" />
			  	<odin:gridDataCol name="aae010" />
			  	<odin:gridDataCol name="aae116" />
			  	<odin:gridDataCol name="aae042" />
			  	<odin:gridDataCol name="ffze" />
			  	<odin:gridDataCol name="salary" />
			  	<odin:gridDataCol name="lsxff" />
			  	<odin:gridDataCol name="salary1" />
			  	<odin:gridDataCol name="a119062tz" />
			  	<odin:gridDataCol name="a119061tz" />
			  	<odin:gridDataCol name="eac152" />
			  	<odin:gridDataCol name="eic027" />
			  	<odin:gridDataCol name="month" />
			  	<odin:gridDataCol name="eae035" />
			  	<odin:gridDataCol name="aae005" />
			  	<odin:gridDataCol name="aae006" />
			  	<odin:gridDataCol name="aae007" />
			  	<odin:gridDataCol name="eic033" />
			  	<odin:gridDataCol name="eaz049" />
			  	<odin:gridDataCol name="eic090" />
			  	<odin:gridDataCol name="eic091" />
			  	<odin:gridDataCol name="eic092" />
			  	<odin:gridDataCol name="eic073" />
			  	<odin:gridDataCol name="eic037" />
			  	<odin:gridDataCol name="aaa154" />
			  	<odin:gridDataCol name="aac054" />
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			    <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			    <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="出生年月" dataIndex="aac006" width="60"/>
				<odin:gridColumn  header="工作时间" dataIndex="aac007" width="60"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" width="80"/>
				<odin:gridColumn  header="退休时间" dataIndex="aic162" width="60"/>
				<odin:gridColumn  header="委托银行" dataIndex="aae008" editor="select" width="80"/>			
				<odin:gridColumn  header="银行账号" dataIndex="aae010" width="200"/>
				<odin:gridColumn  header="发放状态" dataIndex="aae116" editor="select" width="60"/>
				<odin:gridColumn  header="终止时间" dataIndex="aae042" width="60"/>
				<odin:gridColumn  header="发放总额" dataIndex="ffze" width="100"/>
				<odin:gridColumn  header="月基本养老金" dataIndex="salary" width="100"/>
				<odin:gridColumn  header="嘉人薪[2010]113号" dataIndex="a119061tz" width="150"/>
				<odin:gridColumn  header="事业预发补贴450" dataIndex="a119062tz" width="150"/>
				<odin:gridColumn  header="临时性发放" dataIndex="lsxff" width="100"/>
				<odin:gridColumn  header="去除补贴后养老金" dataIndex="salary1" width="150"/>

				<odin:gridColumn  header="人员类别" dataIndex="eac152" editor="select" width="60"/>
				<odin:gridColumn  header="连续工龄" dataIndex="eic027" width="80"/>
				<odin:gridColumn  header="累计缴费年限" dataIndex="month" width="80"/>
				<odin:gridColumn  header="离休二费" dataIndex="eae035" editor="select" width="60"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80" />
				<odin:gridColumn  header="家庭地址" dataIndex="aae006" width="200"/>
				<odin:gridColumn  header="邮编" dataIndex="aae007" width="60" />
				<odin:gridColumn  header="异地发放银行" dataIndex="eaz049" width="200"/>
				<odin:gridColumn  header="行政职务" dataIndex="eic090" editor="select" width="60"/>
				<odin:gridColumn  header="技术职称" dataIndex="eic091" editor="select" width="80"/>
				<odin:gridColumn  header="技术等级" dataIndex="eic092" editor="select" width="60"/>
				<odin:gridColumn  header="市属事业单位离休人员" dataIndex="eic033" editor="select" width="60"/>
				<odin:gridColumn  header="机关工勤人员" dataIndex="eic073" editor="select" width="60"/>
				<odin:gridColumn  header="事改企人员" dataIndex="eic037" editor="select" width="60"/>
				<odin:gridColumn  header="荣誉级别" dataIndex="aaa154" editor="select" width="60"/>
				<odin:gridColumn  header="荣誉时间" dataIndex="aac054" width="60"/>
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>				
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

