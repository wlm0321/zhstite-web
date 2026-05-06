<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>结算日志</title>
<odin:head/>
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
	var userid="<%=userid%>";
</script>
<odin:sysParam/>

<script type="text/javascript" src="MDOpLogList.js"></script>

</head>

<body>
<odin:base>

<table width="98%">
	<tr>
		<td width="795" align="left" valign="top">
			<table cellpadding="0" cellspacing="0" width="98%">
		   		<tr>
		   			<td colspan="4" align="center">
						<table>
							<tr>
								<odin:dateEdit property="opperiods" label="&nbsp;&nbsp;业务期" format="Ym" onchange="opperiodsChange()"/>
								<odin:dateEdit property="opperiode" label="&nbsp;-" format="Ym" onchange="opperiodeChange()"/>
							</tr>
						</table>
					</td>
		   			<td>
						<odin:button text="&nbsp;&nbsp;查&nbsp;&nbsp;询&nbsp;&nbsp;" handler="simpleQueryByDate"/>
					</td>
		   		</tr>
		   	</table>	
		</td>
	</tr>

	<tr>
		<td width="795" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	

<tags:SysParam/>	

<odin:gridSelectColJs name="ead025" codeType="ead025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="aab301" ></odin:gridSelectColJs> 	 	
<odin:gridWithPagingTool property="opLogList" applyTo="grid1" title="结算日志" url="/common/pageQueryAction.do?method=query" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
	width="795" height="455" topToolBar="true">
	<odin:gridJsonDataModel id="eaz083" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aab301" />
		<odin:gridDataCol name="eaz083" />
		<odin:gridDataCol name="eaz035" />
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="eaa026"/>
	  	<odin:gridDataCol name="aae030"/>
	  	<odin:gridDataCol name="aae031"/>
	  	<odin:gridDataCol name="ead025"/>
	  	<odin:gridDataCol name="ead026" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="所属区" dataIndex="aab301" editor="select" codeType="aab301" width="70" />	
		<odin:gridColumn  header="结算号" dataIndex="eaz083" hidden="true" width="70" />
		<odin:gridColumn  header="结算凭证号" dataIndex="eaz035" width="70" />
		<odin:gridColumn  header="业务期" dataIndex="aae002" width="50"/>
		<odin:gridColumn  header="过程名称" dataIndex="eaa026" width="110"/>
		<odin:gridColumn  header="开始时间" dataIndex="aae030" width="110"/>
	  	<odin:gridColumn  header="结束时间" dataIndex="aae031" width="110"/>
	  	<odin:gridColumn  header="处理结果" dataIndex="ead025" editor="select" width="60"/>
	  	<odin:gridColumn  header="处理返回信息" dataIndex="ead026" width="255" renderer="renderEad026" isLast="true" />	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<script>
	Ext.onReady(function(){
		simpleQuery();
	});
</script>
</odin:base>
</body>
</html>

