<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PhotoStat.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
    <odin:buttonForToolBar isLast="true" text="打印单据"  handler="billPrintData" />
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:groupBox title="单位信息(只查询一个单位时输入)">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
           <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="getOrgInsureInfo" selectFailure="orgSearch"/>
	   </tr>
    </table>	
</odin:groupBox>
<odin:groupBox title="条件选择信息1">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">	
	   <odin:tabLayOut />	   
       <odin:textEdit property="aaz001_beg" label="起始单位内码"  />
       <odin:textEdit property="aaz001_end" label="结束单位内码"  />
	   <odin:select property="aab019"  label="企业性质" onchange="changeAab019" codeType="AAB019" />
    </table>	
</odin:groupBox>
<odin:groupBox title="条件选择信息2">
    <table align="center">
       <tr>   
          <td><input type="checkbox" name="noall" checked='checked' onclick="changeNoAll()"/><font size="2">无社保扫描无二代&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>    
          <td><input type="checkbox" name="havesocietynosecond" onclick="changeHaveSocietyNoSecond()"/><font size="2">有二代无社保扫描&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
          <td><input type="checkbox" name="havesecondnosociety" onclick="changeHaveSecondNoSociety()"/><font size="2"/>有社保扫描无二代&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
          <td><input type="checkbox" name="allhave" onclick="changeAllHave()"/><font size="2">有多张照片(社保扫描和二代)</font></td>
       </tr>
    </table>	
</odin:groupBox>

<odin:gridSelectColJs name="aab019" codeType="AAB019"/>
<odin:gridWithPagingTool property="orgstat" title="单位照片人数统计" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
	width="784" height="336" pageSize="500"  url="/com/insigma/siis/local/module/cardmgmt/photostat/GetPhotoInfoByAaz001Action.do?method=getPhotoInfoByAaz001" >
	<odin:gridJsonDataModel id="eab001" root="data" totalProperty="totalCount">
	    <odin:gridDataCol name="aaz001" />
	    <odin:gridDataCol name="eab001" />
		<odin:gridDataCol name="aab019" />
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="allpersonamount"/>
	  	<odin:gridDataCol name="personphoto"/>
	  	<odin:gridDataCol name="aae006" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="单位内码"  dataIndex="aaz001" width="100"/>
	    <odin:gridColumn  header="单位编码"  dataIndex="eab001" width="100"/>
		<odin:gridColumn  header="单位性质" dataIndex="aab019" width="90" editor="select" codeType="AAB019" />
		<odin:gridColumn  header="单位名称" dataIndex="aae044" width="200"/>
		<odin:gridColumn  header="单位总人数" dataIndex="allpersonamount" width="75"/>
	  	<odin:gridColumn  header="人数" dataIndex="personphoto" width="60" />
	  	<odin:gridColumn  header="单位地址" dataIndex="aae006" width="240" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<odin:hidden property="flag" value="noall"/>
<odin:hidden property="aab019_2" />
</odin:base>
</body>
</html>

