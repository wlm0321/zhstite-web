<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>诊疗维护</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<script type="text/javascript" src="chargequery.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="修改(<U>N</U>)" handler="doUpdate" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="doUpdate" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
		<tr>
		<odin:textEdit property="aaa027" label="统筹区编码"  />
		<td colspan="5">
	    	<table>
	    	<tr>
				<odin:dateEdit property="aae002_bg" label="业务年月" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				<odin:dateEdit property="aae002_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				
			</tr>
			</table>
		</td>
	</tr>
	
	<tr>
		<odin:select property="aae100" label="有效标志 " codeType="AAE100" />
		<td colspan="5">
	    	<table>
	    	<tr>
				<odin:dateEdit property="aae030_bg" label="开始日期" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				<odin:dateEdit property="aae030_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				
			</tr>
			</table>
		</td>
	</tr>
	
	<tr>
		<odin:select property="aka016" label="结算标志" codeType="AKA016" />
		<td colspan="5">
	    	<table>
	    	<tr>
				<odin:dateEdit property="aae031_bg" label="结束日期" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				<odin:dateEdit property="aae031_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				
			</tr>
			</table>
		</td>
	</tr>
	
	<tr>
		<odin:textEdit property="aae011" label=" 经办人  " />
		<td colspan="5">
	    	<table>
	    	<tr>
				<odin:dateEdit property="aae036_bg" label="经办时间" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				<odin:dateEdit property="aae036_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
				<td width="23"></td>
				<td align="right" colspan="1" ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			</tr>
			</table>
		</td>
	</tr>
	
   	    
</table>
</odin:groupBox>

<odin:window id="window" width="750" height="450" title="药品明细" src="/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp"></odin:window>
<odin:gridSelectColJs name="aka016" codeType="AKA016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AKA100"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyExcel" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridWithPagingTool property="queryList" title="查询结果" topToolBar="myToolBar" isFirstLoadData="false" rowDbClick="doRDbClick" autoFill="false" forceNoScroll="false" 
	  width="768" height="350" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aaz273" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="akb020" />
      <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="akb070" />
	  <odin:gridDataCol name="aka016" />
	  <odin:gridDataCol name="akb071" />
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae100" />  
	  <odin:gridDataCol name="aae002" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="ekb020" />
	  <odin:gridDataCol name="ekb027" />
	  <odin:gridDataCol name="aae013" isLast="true"/>
	  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="医疗机构费用结算审核扣款数据id" dataIndex="aaz273" width="100"/>
	  <odin:gridColumn  header="定点医疗机构id" dataIndex="aaz107" hidden="true" width="100"/>
	  <odin:gridColumn  header="医疗服务机构编号" dataIndex="akb020" width="180"/>
	  <odin:gridColumn  header="统筹区编码" dataIndex="aaa027"  width="80"/> 
	  <odin:gridColumn  header="诚信金扣款金额" dataIndex="akb070" width="80"/> 
	  <odin:gridColumn  header="结算标志" dataIndex="aka016" editor="select" codeType="AKA016" width="80"/> 
      <odin:gridColumn  header="阳光医保审核扣款金额" dataIndex="akb071" width="80"/>
	  <odin:gridColumn  header="经办时间" dataIndex="aae036"  width="80"/> 
	  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80"/> 
	  <odin:gridColumn  header="有效标志" dataIndex="aae100" editor="select" codeType="AAE100" width="80"/> 
	  <odin:gridColumn  header="业务年月" dataIndex="aae002" width="80"/> 
	  <odin:gridColumn  header="开始日期" dataIndex="aae030"  width="80"/> 
	  <odin:gridColumn  header="结束日期" dataIndex="aae031" width="80"/> 
	  <odin:gridColumn  header="审核扣款金额" dataIndex="ekb020"  width="80"/> 
	  <odin:gridColumn  header="调整金额" dataIndex="ekb027" width="80"/> 
	  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true"/> 
	 
</odin:gridColumnModel>	
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>			
</odin:gridWithPagingTool>

</odin:base>
</body>
</html>
<tags:SysParam/>

