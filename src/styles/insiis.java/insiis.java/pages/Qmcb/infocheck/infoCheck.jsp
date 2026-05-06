<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
    
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>全民参保信息查询</title>
<odin:head/> 
       
<script type="text/javascript" src="infoCheck.js"></script>
<script type="text/javascript" src="infoCheck1Stub.js"></script>
<script type="text/javascript" src="infoCheck2Stub.js"></script>
<script type="text/javascript" src="infoCheck3Stub.js"></script>
<script type="text/javascript" src="infoCheck4Stub.js"></script>
<script type="text/javascript" src="infoCheck5Stub.js"></script>
<script type="text/javascript" src="infoCheck6Stub.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head> 
<body>
<odin:base>
<tags:SysParam/>
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员全民参保信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="单位全民参保信息" id="tab2" isLast="true"></odin:tabItem>       
   </odin:tabModel>
    <odin:tabCont itemIndex="tab1" className="tab1">
    <tags:BasicEmpInfo onPersonSelected="setInfo" onPersonCleared=""/>	
    <odin:groupBox>
		<table>
			<tr>
				<odin:select property="aae145" label="交易类型" codeType="EAJ001" filter="aaa102 not in('6010','6011','6110','6111','6310','6311','6312')"></odin:select>
				<odin:dateEdit property="aae147b" label="时间查询"></odin:dateEdit>
				<odin:dateEdit property="aae147e" label="到"></odin:dateEdit>
			</tr>
			<tr>
				<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
				<odin:select property="kwlx" label="交易状态" codeType="KWLX"></odin:select>
				<td><odin:button handler="sel1" text="查询"></odin:button> </td>
				<odin:hidden property="aac001"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae148" codeType="KWLX" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaj001" codeType="EAJ001" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="eaj001" />			
			  	<odin:gridDataCol name="aae148"/>
			  	<odin:gridDataCol name="aae149" />
			  	<odin:gridDataCol name="eac001" />
			  	   
			  	<odin:gridDataCol name="aae150" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
				<odin:gridColumn  header="社会保障号" dataIndex="aae135" width="120"/>
				<odin:gridColumn  header="交易类型"  dataIndex="eaj001" codeType="EAJ001" editor="select"  width="100"/>
				<odin:gridColumn  header="性别" width="30" dataIndex="aac004" editor="select" codeType="AAC004" />				
				<odin:gridColumn  header="交易状态" dataIndex="aae148" width="120" editor="select" codeType="KWLX"/>
				<odin:gridColumn  header="返回信息" dataIndex="aae149" width="250"/>
				<odin:gridColumn  header="联系方式" dataIndex="eac001" width="100"/>
				 
				<odin:gridColumn  header="交易时间" dataIndex="aae150" width="140" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>		
    </odin:tabCont>
    <odin:tabCont itemIndex="tab2" className="">	
    	<odin:groupBox title="单位信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="setInfo2" dispWidth="250" selectFailure="orgSearch" />
					</tr>
					<tr>
						<odin:select property="aae145a" label="交易类型" codeType="EAJ001" filter="aaa102 in('6010','6011','6110','6111','6310','6311','6312')"></odin:select>
						<odin:dateEdit property="aae147ba" label="时间查询"></odin:dateEdit>
						<odin:dateEdit property="aae147ea" label="到"></odin:dateEdit>
					</tr>
					<tr>
						<odin:select property="kwlxa" label="交易状态" codeType="KWLX"></odin:select>
						
						<td colspan="2" align="center"><odin:button handler="sel2" text="查询"></odin:button> </td>
						
					</tr>
			    </table>		       
		</odin:groupBox>
	<odin:gridSelectColJs name="aab019" codeType="AAB019" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae148" codeType="KWLX" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaj001" codeType="EAJ001" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list2" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin2">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab019" />
				<odin:gridDataCol name="tyxybm" />
				<odin:gridDataCol name="eaj001" />			
			  	<odin:gridDataCol name="aae148"/>
			  	<odin:gridDataCol name="aae149" />
			  	<odin:gridDataCol name="eac001" />	
			  	<odin:gridDataCol name="aab001"/>			  
			  	<odin:gridDataCol name="aae150" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="单位" dataIndex="aab004" width="80"/>
				<odin:gridColumn  header="单位编码" dataIndex="aaz001" width="120"/>
				<odin:gridColumn  header="单位类型" dataIndex="aab019" width="120" codeType="AAB019" editor="select"/>
				<odin:gridColumn  header="统一社会编码" dataIndex="统一社会编码" width="120"/>
				<odin:gridColumn  header="交易类型"  dataIndex="eaj001" codeType="EAJ001" editor="select"  width="100"/>			
				<odin:gridColumn  header="交易状态" dataIndex="aae148" width="120" editor="select" codeType="KWLX"/>
				<odin:gridColumn  header="返回信息" dataIndex="aae149" width="250"/>
				<odin:gridColumn  header="联系方式" dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="组织编码" dataIndex="aab001" hidden="true"/>
				<odin:gridColumn  header="交易时间" dataIndex="aae150" width="140" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>		
    </odin:tabCont>
</odin:tab>
		<!--<table width="100%">
			<tr>
				<td width="750" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
			</tr>
		</table>
		<div id="btnToolBarDiv" style="height: 0"></div>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="查询" handler="ss" />
	</odin:toolBar>
	<odin:groupBox>
		<table>
			<tr>
				<odin:select property="aae145" label="交易类型" codeType="EAJ001"></odin:select>
				<odin:dateEdit property="aae147b" label="时间查询"></odin:dateEdit>
				<odin:dateEdit property="aae147e" label="到"></odin:dateEdit>
			</tr>
			<tr>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="eaj001" codeType="EAJ001" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae144" />
				<odin:gridDataCol name="eaj001" />			
			  	<odin:gridDataCol name="aae148"/>
			  	<odin:gridDataCol name="aae149" />	
			  	<odin:gridDataCol name="aae147" />	  
			  	<odin:gridDataCol name="aae150" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="名称" dataIndex="aac003" width="120"/>
				<odin:gridColumn  header="交易流水号" dataIndex="aae144" width="200"/>
				<odin:gridColumn  header="交易类型"  dataIndex="eaj001" codeType="EAJ001" editor="select"  width="100"/>
				<odin:gridColumn  header="交易返回状态" dataIndex="aae148" width="40"/>
				<odin:gridColumn  header="交易状态" dataIndex="aae149" width="150"/>
				<odin:gridColumn  header="交易发送时间" dataIndex="aae147" width="140"/>
				<odin:gridColumn  header="交易返回时间" dataIndex="aae150" width="140" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
--></odin:base>
</body>
</html>

