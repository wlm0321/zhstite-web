<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>征缴月结算</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="batchexecutebusiness.js"></script>
<script type="text/javascript" src="getExecutePlanStub.js"></script>
<script type="text/javascript" src="getBusinessRecordStub.js"></script>
<script type="text/javascript" src="rollbackallStub.js"></script>
<script type="text/javascript" src="sendfinanceStub.js"></script>
<script type="text/javascript" src="backfinanceStub.js"></script>
<script type="text/javascript" src="checkBlackStub.js"></script>
<script type="text/javascript" src="completeStub.js"></script>
</head>
<body>
<odin:base>

	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="执行(<U>v</U>)" handler="done" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" isLast="true" handler="query" iconCls="iconToolBarBtnQuery"/>
</odin:toolBar>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
%>
<odin:form   action="/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/ExecuteAction.do?method=execute" method="post">

  <table>
  	<tr><odin:hidden property="aae002_s" value="<%=date%>" /></tr>
  </table>
     <odin:groupBox title="执行条件">
		<table>
		   <tr><odin:dateEdit property="time" label="结算日期"></odin:dateEdit></tr>
		   <tr>
		      <td><font size="2">&nbsp;&nbsp;结算类型:</font></td>
	   		  <td><odin:radio property="workplace3" value="1" label="全部结算"/></td>
	   		  <td><odin:radio property="workplace3" value="2" label="按单位结算"/></td>
		   </tr>
		   <tr>
		      <tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="500"/>
		   </tr>
		</table>
	</odin:groupBox>
 <div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaa030" codeType="EAA030"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="aa60list"  title="执行计划" width="784"
			height="200" applyTo="div_grid1"   rowDbClick="doRowDClick" >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz083" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="eaa026"  />
				<odin:gridDataCol name="eaa027"  />
				<odin:gridDataCol name="eaa025"/>
				<odin:gridDataCol name="eaa032"/>
				<odin:gridDataCol name="eaa028" />
				<odin:gridDataCol name="aae002"    />
				<odin:gridDataCol name="eaa030" />
				<odin:gridDataCol name="eaa031" />
				<odin:gridDataCol name="do" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="20" dataIndex="check" editor="checkbox" edited="true"/>
				<odin:gridColumn id="yes" header="计划明细ID" align="center"
					width="100" dataIndex="eaz083" hidden="true" />
				<odin:gridColumn header="业务类型" editor="select" edited="false" hidden="true"
					codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="过程中文名称" width="40" 
					dataIndex="eaa026" />
				<odin:gridColumn header="过程定义" width="90" required="true"
					 dataIndex="eaa027" hidden="true"/>
				<odin:gridColumn header="执行周期" width="40" required="true" hidden="true"
					dataIndex="eaa025" align="center" />
				<odin:gridColumn header="执行优先级" width="40" required="true" hidden="true"
					dataIndex="eaa032" align="center" />
				<odin:gridColumn header="末次执行时间" 
					width="50" align="center" dataIndex="eaa028"  hidden="true"/>
				<odin:gridColumn header="应执行期" width="40" dataIndex="aae002"
					align="center" />
				<odin:gridColumn header="执行状态" codeType="EAA030" editor="select" edited="false" hidden="true"
					width="50" align="center" dataIndex="eaa030"  />
				<odin:gridColumn header="执行情况" width="90" hidden="true" dataIndex="eaa031" />
				<odin:gridColumn header="操 作" width="230" renderer="doOption" dataIndex="do" edited="false" editor="text" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
		</odin:form>
		<odin:groupBox title="日志查询"> 
  		
		<div id="div_grid2"></div>  
		<odin:gridSelectColJs name="ead025" codeType="EAD025"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ab90list"  title="日志查询" width="760"
			height="220" applyTo="div_grid2">
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz315" />
				<odin:gridDataCol name="eaz083" />
				<odin:gridDataCol name="aae002"  />
				<odin:gridDataCol name="aae030"  />
				<odin:gridDataCol name="aae031" />
				<odin:gridDataCol name="ead025"/>
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="ead026"    />
				<odin:gridDataCol name="aae036"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="批量业务处理日志ID" align="center"
					width="20" dataIndex="aaz315" hidden="true" />
				<odin:gridColumn header="计划明细ID"  hidden="true"
					 width="20" dataIndex="eaz083" align="center" />
				<odin:gridColumn header="业务期" width="40" align="center"
					dataIndex="aae002" />
				<odin:gridColumn header="开始时间" width="40" 
					align="center" dataIndex="aae030" />
				<odin:gridColumn header="结束时间" width="45" required="true"
					dataIndex="aae031" align="center" />
				<odin:gridColumn header="处理结果" width="45" codeType="EAD025" editor="select" edited="false" 
					dataIndex="ead025" align="center" />
				<odin:gridColumn header="组织ID" 
					width="50" align="center" dataIndex="aaz001"  />
				<odin:gridColumn header="处理返回信息" width="90" dataIndex="ead026"
					align="center" />
				<odin:gridColumn header="经办时间" width="40" dataIndex="aae036"
					align="center" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
		</odin:groupBox>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

