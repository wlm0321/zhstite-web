<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="DeadImportQuery.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:groupBox title="人员基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>  
				 	<odin:select property="eae003" codeType="eae003" label="待遇类别"/>
				 <odin:dateEdit property="start_time" label="开始日期"  onchange="doChangeDate(this)" />
				 <odin:dateEdit property="end_time" label="结束日期"  onchange="doChangeDate(this)"/>
				</tr>
			</table>
		</odin:groupBox>	

<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="street" codeType="eab009" ></odin:gridSelectColJs>

		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>

<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520"  url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  		<odin:gridDataCol name="aac001" />
 		<odin:gridDataCol name="eae003" />
 		<odin:gridDataCol name="eae007" />
 		<odin:gridDataCol name="aab001" />
 		<odin:gridDataCol name="company" />
		<odin:gridDataCol name="idnum" />
	  	<odin:gridDataCol name="num"/>
	  	<odin:gridDataCol name="name1"/>
	  	<odin:gridDataCol name="tel"/>
	  	<odin:gridDataCol name="aae116"/>
	  	<odin:gridDataCol name="street"/>
	  	<odin:gridDataCol name="address"/>
	  		 
	  	<odin:gridDataCol name="county"/>
	  	  	
	  	<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac004" />
		<odin:gridDataCol name="aic335"/>
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="aac031"/>
		<odin:gridDataCol name="eac014" />
		<odin:gridDataCol name="aac032"/>
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aae005"/>
		<odin:gridDataCol name="aic340" />
		<odin:gridDataCol name="aac030"   />
		<odin:gridDataCol name="aic337"  isLast="true" />
		</odin:gridJsonDataModel>
<odin:gridColumnModel>
 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>	
 		<odin:gridColumn  header="待遇类别"  dataIndex="eae003" width="50" hidden="true"/>
 		<odin:gridColumn  header="待遇开始时间"  dataIndex="eae007" width="50" hidden="true"/>		
 		<odin:gridColumn  header="单位编码"  dataIndex="aab001" width="50"/>
 		<odin:gridColumn  header="单位"  dataIndex="company" width="100"/>
		<odin:gridColumn  header="社保身份证" dataIndex="idnum" width="55"/>
		<odin:gridColumn  header="手册编号" dataIndex="num" width="50"/>
		<odin:gridColumn  header="社保姓名" dataIndex="name1" width="55"/>
		<odin:gridColumn  header="电话" dataIndex="tel"  width="55"/>
		<odin:gridColumn  header="发放状态" dataIndex="aae116" width="55"  codeType="aae116"  editor="select"/>
		<odin:gridColumn  header="街道" dataIndex="street" width="55"  codeType="eab009"  editor="select"/>
		<odin:gridColumn  header="地址" dataIndex="address" width="55"/>
		
		<odin:gridColumn  header=" " dataIndex="county" width="55"/>
		
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
		<odin:gridColumn  header="性别" dataIndex="aac004" width="55"/>
		<odin:gridColumn  header="死亡日期" dataIndex="aic335" width="55"/>
		<odin:gridColumn  header="公民身份证" dataIndex="aae135" width="55"/>
		<odin:gridColumn  header="居委会" dataIndex="aac031" width="55"/>	
		<odin:gridColumn  header="户主姓名" dataIndex="eac014" width="55"/>
		<odin:gridColumn  header="街路巷" dataIndex="aac032" width="55"/>
		<odin:gridColumn  header="门楼祥址" dataIndex="aae006" width="55"/>
		<odin:gridColumn  header="联系电话" dataIndex="aae005" width="55"/>
		<odin:gridColumn  header="受理时间" dataIndex="aic340" width="55"/>
		<odin:gridColumn  header="死亡年龄" dataIndex="aac030" width="55"    />
		<odin:gridColumn  header="导入时间" dataIndex="aic337" width="55"   isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
     		'totalCount':0,
			 		'data':[]	
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

