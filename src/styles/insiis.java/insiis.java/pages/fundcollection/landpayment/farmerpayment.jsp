<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>221文件农婚知青补缴申请</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="farmerpayment.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/landpayment/FarmersaveAction.do?method=farmersave" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	

	
	
			
	<table width="100%">
		<tr>
			<td><odin:groupBox title="查询条件">
			    <table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnits" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
		    				<odin:hidden property="aac003"/>
				<odin:hidden property="eac001"/>
								<odin:hidden property="aae135"/>
							<odin:hidden property="aaa121"/>
								<odin:hidden property="aic008"/>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aaa115"/>
					<odin:hidden property="aaa116"/>
					<odin:hidden property="grid_aaz157"/>
					<odin:hidden property="grid_aaz159"/>
					<odin:hidden property="grid_aae140"/>
					<odin:hidden property="grid_ezd001"/>
					<odin:hidden property="grid_aic020"/>
					<odin:hidden property="grid_eaa048"/>
					<odin:hidden property="grid_aaz289"/>
					<odin:hidden property="grid_aab033"/>
				
			</odin:groupBox></td>
		</tr>
	</table>
	
	
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	 document.all.aaa121.value='A21005';
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

