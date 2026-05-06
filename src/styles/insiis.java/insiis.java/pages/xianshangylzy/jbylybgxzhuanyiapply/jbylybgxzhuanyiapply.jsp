<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<meta http-equiv="Pragma" content="no-cache">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<script type="text/javascript" src="jbylybgxzhuanyiapply.js"></script>
	
	<script type="text/javascript" src="getAGA001Stub.js"></script>
	<script type="text/javascript">
		var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
	</script>
	<tags:ShortcutKey/>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="获取流水号(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>

	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	
	<tags:BasicEmpInfo onPersonSelected="checkPersonTransoutState" onPersonCleared=""/>
	
	
			<odin:form action="/com/insigma/siis/local/module/xianshangylzy/jbylybgxzhuanyiapply/SaveAction.do?method=save" >
			
		<table width="100%" > 
			<tr>
				<td><odin:groupBox title="基本信息">
					<table width="100%">
						<tr>
							<odin:textEdit property="aga001" label="权力事项流水号" readonly="true"/>
							<odin:select property="aa031" label="转入地所在市" maxlength="100" codeType="AAA027" required="true" onchange="getAab031"
							filter=" aaa102 in ('330000','330100','330200','330300','330400','330500','330600','330700','330800','330900','331000','331100') " />
							
							<odin:select property="aab031" label="市（区、县）" maxlength="100" codeType="AAA027" required="true" />
						</tr>
						<tr>
							<odin:textEdit property="aae005" label="手机号码" required="true"  />
							<odin:select property="aa027" label="转出地所在市" maxlength="100" required="true" codeType="AAA027" onchange="getAaa027"
							filter=" aaa102 in ('330000','330100','330200','330300','330400','330500','330600','330700','330800','330900','331000','331100') "/>							
							<odin:select property="aaa027" label="市（区、县）" maxlength="100" required="true" codeType="AAA027"/>							
						</tr>
						
						<tr>
							<odin:textEdit property="aae013" label="备注" maxlength="100" colspan="6" size="" />												
						</tr>
						
						<tr>
							<!-- 补充隐藏字段 -->
						    <odin:hidden property="aac001"/> <!-- 人员编码 -->
						    <odin:hidden property="aac003"/> <!-- 人员姓名 -->
						    <odin:hidden property="aae135"/> <!-- 身份证号码 -->
						    <odin:hidden property="aae100"/>
						    <odin:hidden property="aae036"/>
						    <odin:hidden property="bke420"/>
						    <odin:hidden property="aae011"/>
						    <odin:hidden property="aaa027_1"/>
						    <odin:hidden property="saveflag"/>
						    <odin:hidden property="saveflag1"/>
						    <odin:hidden property="flagcheck"/>
						    <odin:hidden property="aaz308"/> <!-- 序号 -->
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
		</table>								  	
	</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		document.all.saveflag.value="0";
		document.all.saveflag1.value="0";
	    document.all.aac001.value='<%=request.getParameter("aac001") != null ? request.getParameter("aac001") : ""%>';
	    document.all.aga001.value='<%=request.getParameter("aga001") != null ? request.getParameter("aga001") : ""%>';
	    var aac001 = document.all.aac001.value;
	    if(aac001 != "null" && aac001 != ""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }		    
	    //query();
	    getAaa027();
	    getAab031();
	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

