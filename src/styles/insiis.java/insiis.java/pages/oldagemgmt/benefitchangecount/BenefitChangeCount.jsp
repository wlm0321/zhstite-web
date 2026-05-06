<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇增减统计</title>
<odin:head/>
<script type="text/javascript" src="BenefitChangeCount.js"></script>
<script type="text/javascript" src="ylzsjtStub.js"></script>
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
<table width="100%" align="center" >
	<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>					
					<tags:BasicCorpInfoSimple selectSuccess="doChange"/> 							 		 
					<odin:dateEdit property="aae002" label="统计年月" format="Ym"  required="true"/>   
				</tr>
				<tr>					
					<odin:select property="aae011" codeType="aae011" label="操作员"/> 
					<odin:dateEdit property="aae036" label="操作时间" onchange="aae036Date(this)"/>  
					<odin:select property="aab301" codeType="AAB301" label="分区查询" required="true" filter=" aaa102 in ('330402','330411') "/> 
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
		<odin:gridSelectColJs name="eic030" codeType="eic030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic031" codeType="eic031" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae011" codeType="aae011" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa111" codeType="aaa111" ></odin:gridSelectColJs> 
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
 			<odin:buttonForToolBar text="生成查询数据" handler="scsj"></odin:buttonForToolBar> 			
 			<odin:separator/>
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>
 			<odin:separator/>
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery1" iconCls="iconToolBarBtnQuery"/>
 			<odin:separator/>
 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" pageSize="1000" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aaa111" />	
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="aab001" />		
		 		<odin:gridDataCol name="aab004" />
			  	<odin:gridDataCol name="eac001"/>
			  	<odin:gridDataCol name="aac003"/>
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac007"/>
			  	<odin:gridDataCol name="eic022"/>
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="aic161"/>
			  	<odin:gridDataCol name="aae008"/>
			  	<odin:gridDataCol name="eaz049"/>
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="yylj"/>
				<odin:gridDataCol name="zjtxgz"/>
				<odin:gridDataCol name="yzjylj"/>
				<odin:gridDataCol name="bfje"/>
				<odin:gridDataCol name="zjrs"/>
				<odin:gridDataCol name="eic030"/>
				<odin:gridDataCol name="aae042"/>
				<odin:gridDataCol name="aic249"/>
				<odin:gridDataCol name="aic250"/>
				<odin:gridDataCol name="grzh"/>
				<odin:gridDataCol name="eic015"/>
				<odin:gridDataCol name="eac046"/>
				<odin:gridDataCol name="jstxgz"/>
				<odin:gridDataCol name="jsrs"/>
				<odin:gridDataCol name="eic031" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="30"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="55"  hidden="true"/>
		 		<odin:gridColumn  header="单位内码" dataIndex="aaz001" width="55"  hidden="true"/>
		 		<odin:gridColumn  header="操作员" dataIndex="aae011" editor="select" width="50"/>
		 		<odin:gridColumn  header="操作时间" dataIndex="aae036" width="70"/>
		 		<odin:gridColumn  header="专管员" dataIndex="aaa111" editor="select" width="50"/>
		 		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
		 		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>	 		
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="工作时间" dataIndex="aac007" width="60"/>
				<odin:gridColumn  header="累计缴费年限" dataIndex="eic022" width="80"/>
				<odin:gridColumn  header="退休日期" dataIndex="aic162" width="70"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" width="80"/>
				<odin:gridColumn  header="委托银行" dataIndex="aae008" editor="select" width="80"/>
				<odin:gridColumn  header="异地发放银行" dataIndex="eaz049" width="200"/>			
				<odin:gridColumn  header="银行账号" dataIndex="aae010" width="200"/>
				<odin:gridColumn  header="原养老金" dataIndex="yylj" width="100" editor="number" edited="false"/>
				<odin:gridColumn  header="月养老金" dataIndex="zjtxgz" width="100" editor="number" edited="false"/>
				<odin:gridColumn  header="月增加养老金" dataIndex="yzjylj" width="100"/>
				<odin:gridColumn  header="补发金额" dataIndex="bfje" width="60"/>
				<odin:gridColumn  header="增加人数" dataIndex="zjrs" width="60"/>
				<odin:gridColumn  header="增加原因" dataIndex="eic030" editor="select" width="100"/>
				<odin:gridColumn  header="死亡日期" dataIndex="aae042" width="60"/>
				<odin:gridColumn  header="丧葬费" dataIndex="aic249" width="60"/>
				<odin:gridColumn  header="抚恤金" dataIndex="aic250" width="100"/>
				<odin:gridColumn  header="个人帐(专)户额" dataIndex="grzh" width="120"/>
				<odin:gridColumn  header="扣款金额" dataIndex="eic015" width="60"/>
				<odin:gridColumn  header="支付金额" dataIndex="eac046" width="60"/>
				<odin:gridColumn  header="月养老金" dataIndex="jstxgz" width="60" editor="number" edited="false"/>
				<odin:gridColumn  header="减少人数" dataIndex="jsrs" width="60"/>
				<odin:gridColumn  header="减少原因" dataIndex="eic031" editor="select" width="100" isLast="true"/>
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


<script>
	Ext.onReady(function(){
		document.all.aae002.value=SysParam.pyym; 
	
	});
</script>

</odin:base>
</body>
</html>
<tags:SysCalControl/>

