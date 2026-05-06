<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=GBK">
	<title>Insert title here</title>
	<%	
		response.setHeader("Pragma","No-cache") ;
		response.setHeader("Cache-Control","no-cache");
		response.setDateHeader("Expires", 0);
		response.setCharacterEncoding("GBK");
	%> 
	<odin:head/>
	
	<odin:MDParam></odin:MDParam> 
	<script type="text/javascript" src="ylzhuanyilxhprint.js"></script>
	<script type="text/javascript" src="queryZyD02ByAga001Stub.js"></script>
	<script type="text/javascript">
		var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
	</script>
</head>

<body> 

	<odin:base>
	
		<tags:ShortcutKey/>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
		</odin:toolBar>
	
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
		</table>
		
		<tags:BasicEmpInfo onPersonSelected="checkPersonTransinState" onPersonCleared=""/>
		
		<odin:form action="/com/insigma/siis/local/module/xianshangylzy/ybzlslprint/SaveAction.do?method=save" >
			<table width="100%" > 
				<tr>
				    <td>
					    <odin:groupBox title="查询条件"> 
					        <table>
						      <tr>
						         <td>
							        <odin:textEdit property="aga001"  label="权力事项流水号" />  
						         </td>	         
							  </tr>
						  </table>
					    </odin:groupBox>
					</td>
				</tr>
				<tr>
					<td><odin:groupBox title="基本医疗保险关系转移函信息">
						<table width="100%">
							<tr>
								<odin:textEdit property="aae009" label="转入地医保机构开户全称" maxlength="100" required="true"/>
								<odin:textEdit property="bae005" label="转入地电话" maxlength="20" required="true" />
									
								<odin:textEdit property="bae214" label="机构地址" maxlength="100" required="true" />
							</tr>
							<tr>
								<odin:textEdit property="bae007" label="机构邮整编码" maxlength="20" required="true" />
								<odin:textEdit property="eab218" label="开户银行" maxlength="100" required="true"/>
								<odin:textEdit property="aae010" label="银行账号" maxlength="100" required="true" />
													
							</tr>
							<tr>			
							    <odin:hidden property="aaz308"/> <!-- 序号 -->								
							</tr>
						</table>
					</odin:groupBox></td>
				</tr>
			</table>								  	
		</odin:form>		    	
	</odin:base>

	<script >   
	   Ext.onReady(function(){		
			var aac001='<%=request.getParameter("aac001")%>';
		    if(aac001!="null"&&aac001!=""){
				odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
				                   {'personId':""+aac001},
				                   intelligentSearch_setPersonDetails,
				                   null);
		    }	
		});            
	</script>
	
</body>

</html>

