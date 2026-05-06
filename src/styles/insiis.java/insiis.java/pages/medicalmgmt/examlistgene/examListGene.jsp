<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>体检人员名单生成</title>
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
<script type="text/javascript" src="examListGene.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/examlistgene/GeneAction.do?method=gene" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true" iconCls="" />
</odin:toolBar>

<tags:SysParam/>

<table width="98%">
	<tr>
		<td>
			<odin:groupBox title="体检人员名单生成" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:textEdit property="aae001" label="生成年度" maxlength="8" colspan="4" onchange="aae001Change()"/>
			   			<td colspan="2">
			   				<table>
			   					<tr>
			   						<td align="center" >
			   							<odin:button text="&nbsp;&nbsp;生&nbsp;&nbsp;成&nbsp;&nbsp;" handler="doGene"/>
			   						</td>
			   					</tr>
			   				</table>
			   			</td>
			   		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
</table>

<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;  
        document.all.aae001.value = data[0].aae001;
	});
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

