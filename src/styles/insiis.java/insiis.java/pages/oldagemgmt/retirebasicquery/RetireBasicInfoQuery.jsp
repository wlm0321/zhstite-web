<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本档案信息查询</title>
<odin:head/>

<script type="text/javascript" src="RetireBasicInfoQuery.js"></script>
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

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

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
					<odin:select property="aaa111" label="专管员" data="['1', '张绮、丁莉'],['2', '浦金明、楼灵霞'],['3', '金维佳、黄云龙'],['4', '李斌、舒畅'],['5', '221土征']"/>  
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
		<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaz289" codeType="aaz289" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab030" codeType="eab030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic071" codeType="eic071" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic072" codeType="eic072" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac014" codeType="aac014" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic026" codeType="eic026" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa154" codeType="aaa154" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="eic024" codeType="eic024" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic025" codeType="eic025" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic035" codeType="eic035" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic036" codeType="eic036" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac020" codeType="aac020" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa152" codeType="aaa152" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic081" codeType="eic081" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac310" codeType="eac310" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aab301" codeType="aab301" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic028" codeType="eic028" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic034" codeType="eic034" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="tda002" codeType="TDA002" ></odin:gridSelectColJs> 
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
				<odin:gridDataCol name="zgy" />	
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aab301" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />	
				<odin:gridDataCol name="dweab009" />					
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac006" />
			  	<odin:gridDataCol name="aic334" />
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aic161" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="aae008" />
			  	<odin:gridDataCol name="aae010" />
			  	<odin:gridDataCol name="aae116" />
			  	<odin:gridDataCol name="aae042" />
			  	<odin:gridDataCol name="eae003" />
			  	<odin:gridDataCol name="aaz289" />
			  	<odin:gridDataCol name="eic020" />
			  	<odin:gridDataCol name="month" />			 
			  	<odin:gridDataCol name="eic016" />
			  	<odin:gridDataCol name="eic017" />
			  	<odin:gridDataCol name="aic165" />
			  	<odin:gridDataCol name="aic167" />
			  	<odin:gridDataCol name="aae005" />
			  	<odin:gridDataCol name="aae006" />
			  	<odin:gridDataCol name="aae007" />
			  	<odin:gridDataCol name="eaz049" />
			  	<odin:gridDataCol name="eab009" />
			  	<odin:gridDataCol name="eab030" />
			  	<odin:gridDataCol name="eic112" />
			  	<odin:gridDataCol name="yjbylj" />
			  	<odin:gridDataCol name="salary" />
			  	<odin:gridDataCol name="bfje" />
			  	<odin:gridDataCol name="ffze" />
			  	<odin:gridDataCol name="eic072" />
			  	<odin:gridDataCol name="eic071" />
			  	<odin:gridDataCol name="aac014" />
			  	<odin:gridDataCol name="eic026" />
			  	<odin:gridDataCol name="aaa154" />
			  	<odin:gridDataCol name="aac054" />
			  	<odin:gridDataCol name="aac020" />
			  	<odin:gridDataCol name="aaa152" />
			  	<odin:gridDataCol name="eic024" />
			  	<odin:gridDataCol name="eic025" />
			  	<odin:gridDataCol name="eic035" />
			  	<odin:gridDataCol name="eic036" />
			  	<odin:gridDataCol name="eic081" />
			  	<odin:gridDataCol name="eic083" />
			  	<odin:gridDataCol name="eac304" />
			  	<odin:gridDataCol name="eac310" />
			  	<odin:gridDataCol name="eic097" />
			  	<odin:gridDataCol name="eic028" />
			  	<odin:gridDataCol name="eic034" />
			  	<odin:gridDataCol name="tda002" />
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header="专管员"  dataIndex="zgy" width="100"/>
				<odin:gridColumn  header="行政区"  dataIndex="aab301" editor="select" width="100"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
				<odin:gridColumn  header="单位街道" dataIndex="dweab009" width="60"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			    <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			    <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="出生年月" dataIndex="aac006" width="100"/>
				<odin:gridColumn  header="档案记载时间" dataIndex="aic334" width="100"/>
				<odin:gridColumn  header="工作时间" dataIndex="aac007" width="60"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" width="80"/>
				<odin:gridColumn  header="退休时间" dataIndex="aic162" width="100"/>
				<odin:gridColumn  header="委托银行" dataIndex="aae008" editor="select" width="80"/>			
				<odin:gridColumn  header="银行账号" dataIndex="aae010" width="200"/>
				<odin:gridColumn  header="发放状态" dataIndex="aae116" editor="select" width="60"/>
				<odin:gridColumn  header="终止时间" dataIndex="aae042" width="60"/>
				<odin:gridColumn  header="险种" dataIndex="eae003" editor="select" width="60"/>
				<odin:gridColumn  header="缴费类型" dataIndex="aaz289" editor="select" codeType="aaz289" width="100"/>
				<odin:gridColumn  header="土保缴费月数" dataIndex="eic020" width="80"/>
				<odin:gridColumn  header="累计缴费年限" dataIndex="month" width="80"/>
				<odin:gridColumn  header="低保缴费年限" dataIndex="eic016" width="80"/>
				<odin:gridColumn  header="缴费系数" dataIndex="eic017" width="60"/>
				<odin:gridColumn  header="缴费系数" dataIndex="eic017" width="60"/>
				<odin:gridColumn  header="退休个人账户储存额" dataIndex="aic165" width="200"/>
				<odin:gridColumn  header="退休个人账户个人部分储存额" dataIndex="aic167" width="250"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80" />
				<odin:gridColumn  header="家庭地址" dataIndex="aae006" width="200"/>
				<odin:gridColumn  header="邮编" dataIndex="aae007" width="60" />
				<odin:gridColumn  header="异地发放银行" dataIndex="eaz049" width="200"/>
				<odin:gridColumn  header="街道" dataIndex="eab009" editor="select" width="60"/>
				<odin:gridColumn  header="社区" dataIndex="eab030" editor="select" width="60"/>
				<odin:gridColumn  header="退休时核定养老金" dataIndex="eic112" width="100"/>
				<odin:gridColumn  header="月基本养老金" dataIndex="yjbylj" width="100"/>
				<odin:gridColumn  header="月养老金" dataIndex="salary" width="100"/>
				<odin:gridColumn  header="补发金额" dataIndex="bfje" width="100"/>
				<odin:gridColumn  header="本月发放总额" dataIndex="ffze" width="100"/>
				<odin:gridColumn  header="人员类别" dataIndex="eic072" editor="select" width="100" />
				<odin:gridColumn  header="低保标志" dataIndex="eic071" editor="select" width="100" />
				<odin:gridColumn  header="技术职称" dataIndex="aac014" editor="select" width="60"/>
				<odin:gridColumn  header="技术职务" dataIndex="eic026" editor="select" width="60"/>
				<odin:gridColumn  header="荣誉级别" dataIndex="aaa154" editor="select" width="60"/>
				<odin:gridColumn  header="荣誉时间" dataIndex="aac054" width="60"/>
				<odin:gridColumn  header="行政职务" dataIndex="aac020" editor="select" width="60"/>
				<odin:gridColumn  header="军转级别" dataIndex="aaa152" editor="select" width="60"/>
				<odin:gridColumn  header="军转干部" dataIndex="eic024" editor="select" width="60"/>
				<odin:gridColumn  header="53年前入伍" dataIndex="eic025" editor="select" width="100"/>
				<odin:gridColumn  header="工商业者身份" dataIndex="eic035" editor="select" width="100"/>
				<odin:gridColumn  header="53年前参加工作" dataIndex="eic036" editor="select" width="100"/>
				<odin:gridColumn  header="【221文件】人员类别" dataIndex="eic081" editor="select" width="100"/>
				<odin:gridColumn  header="【221文件】补缴年限" dataIndex="eic083"  width="100"/>
				<odin:gridColumn  header="知青下乡年限" dataIndex="eac304"  width="100"/>
				<odin:gridColumn  header="是否221延缴人员" dataIndex="eac310" editor="select" width="100"/>
				<odin:gridColumn  header="10年转15年年限" dataIndex="eic097" width="80"/>
				<odin:gridColumn  header="国企职教幼教" dataIndex="eic028" editor="select" width="100"/>
				<odin:gridColumn  header="政改企退休人员" dataIndex="eic034" editor="select" width="100"/>
				<odin:gridColumn  header="是否享受市级军转补贴" dataIndex="tda002" editor="select" width="100"/>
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

