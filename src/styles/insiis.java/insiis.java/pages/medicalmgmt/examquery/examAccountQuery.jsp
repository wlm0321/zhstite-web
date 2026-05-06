<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
</head>
<odin:MDParam></odin:MDParam>
<tags:SysParam/>
<body>
<odin:base>
<script type="text/javascript" src="examAccountQuery.js"></script>

<tags:BasicExcelReadAndExp/>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:ShortcutKey/>
<odin:tab id="tab" width="100%" height="500" tabchange="change">
		   <odin:tabModel>
		       <odin:tabItem title="账户信息" id="tab1" ></odin:tabItem>
		       <odin:tabItem title="人员医保账户明细信息" id="tab2" isLast="true"></odin:tabItem>
	       </odin:tabModel>
			<odin:tabCont itemIndex="tab1" className="">
			    <br>
				<odin:groupBox title="年度选择">
					<table border="0" id="myform2"  width="75%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:hidden property="citymoney"/>
						     <odin:hidden property="aac001" value='<%=request.getParameter("aac001") %>'/>
						     <odin:hidden property="tab" value='<%=request.getParameter("tab") %>'/>
						     <odin:textEdit property="aae001" label="年度" maxlength="8"  ></odin:textEdit>
						     <td align="right"><odin:button text="查询"  handler="getMedicalAccountInfos"/></td>
						   </tr>	  		   
					</table>
		        </odin:groupBox>
		      <odin:gridSelectColJs name="aae140" codeType="AAE140"/>
			  <odin:editgrid property="kc75" title="体检账户明细" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar2" autoFill="false" width="762" height="350"> 
					<odin:gridJsonDataModel >
					    <odin:gridDataCol name="aae001"/>
					    <odin:gridDataCol name="aae140"/>
					  	<odin:gridDataCol name="ekb028"/>
					  	<odin:gridDataCol name="ekb030"/>
					  	<odin:gridDataCol name="zhye"/>
					  	<odin:gridDataCol name="aae013" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					    <odin:gridRowNumColumn />
					    <odin:gridColumn  header="年度" dataIndex="aae001"  width="60"/>
					    <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" edited="false" width="80"/>
						<odin:gridColumn  header="划入金额" dataIndex="ekb028" width="100"/>
						<odin:gridColumn  header="账户使用金额" dataIndex="ekb030" width="120"/>
						<odin:gridColumn  header="账户余额" dataIndex="zhye" width="120"/>
			            <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="100" />
					</odin:gridColumnModel>
						<odin:gridJsonData>
							{
						 		data:[]	
							}
						</odin:gridJsonData>
				</odin:editgrid>
			</odin:tabCont>
			
			<odin:tabCont itemIndex="tab2" className="">
				  <br>
					<odin:groupBox title="年度选择">
						<table border="0" id="myform2"  width="75%"  cellpadding="0" cellspacing="0">              
							   <tr>
							     <odin:textEdit property="eke004" label="年度" maxlength="8"  ></odin:textEdit>
							     <td>
							        <table align="left">
							           <tr>
							              <odin:dateEdit property="aae036beg" label="经办时间" onchange="changeAae036beg(this)" size="13"/>
							              <td>----</td>
							              <odin:dateEdit property="aae036end" size="13" onchange="changeAae036end(this)"/>
							           </tr>
							        </table>
							     </td>                 
							     <td align="right"><odin:button text="查询"  handler="getMedicalAccountInfo"/></td>  
							   </tr>	  		   
						</table>
			        </odin:groupBox>
				<odin:toolBar property="myToolBar">
					 <odin:separator />
					 <odin:fill></odin:fill> 
					 <odin:separator />
					 <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>  		  
					 <odin:separator />
					 <odin:buttonForToolBar text="打印明细信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
				</odin:toolBar>   
				<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
				<odin:gridSelectColJs name="aaa127" codeType="AAA127" ></odin:gridSelectColJs>
				<odin:gridWithPagingTool property="kc76" autoFill="false" title="人员体检账户明细信息" pageSize="20" 
     				 url="/common/pageQueryAction.do?method=query" width="762" height="320" isFirstLoadData="true" forceNoScroll="false">
					<odin:gridJsonDataModel >
						<odin:gridDataCol name="aac001" />
					  	<odin:gridDataCol name="aae001"/>
					  	<odin:gridDataCol name="aae140"/>
					  	<odin:gridDataCol name="aaa127"/>
					  	<odin:gridDataCol name="aae036"/>
					  	<odin:gridDataCol name="aae019"/>
					  	<odin:gridDataCol name="eke011"/>
					  	<odin:gridDataCol name="eke012"/>
					  	<odin:gridDataCol name="aae011"/>
					  	<odin:gridDataCol name="aae013" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					    <odin:gridRowNumColumn />
					    <odin:gridColumn  id="yes" header="人员ID" dataIndex="aac001" hidden="true" width="60"/>
						<odin:gridColumn  header="年度" dataIndex="aae001" width="60"/>
						<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" edited="false" width="80"/>
						<odin:gridColumn  header="收支类型" dataIndex="aaa127" editor="select" edited="false" width="80"/>
						<odin:gridColumn  header="经办时间" dataIndex="aae036"  width="120"/>
						<odin:gridColumn  header="收支金额" dataIndex="aae019"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
					  	<odin:gridColumn  header="收支前账户余额" dataIndex="eke011"  countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
					  	<odin:gridColumn  header="收支后账户余额" dataIndex="eke012"  countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>	
					  	<odin:gridColumn  header="经办人" dataIndex="aae011" width="80" edited="false" />
					    <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="80" />
					  	
					</odin:gridColumnModel>
						<odin:gridJsonData>
							{
						 		data:[]	
							}
						</odin:gridJsonData>
				</odin:gridWithPagingTool>
			</odin:tabCont>
		</odin:tab>
</odin:base>
<script>

</script>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

