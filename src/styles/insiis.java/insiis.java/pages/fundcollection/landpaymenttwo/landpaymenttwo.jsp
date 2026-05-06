<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农婚知青4年10个月改15年</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="landpaymenttwo.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="loadStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/landpaymenttwo/SaveAction.do?method=save" method="post">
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
					<tags:BasicCorpInfoSimple selectSuccess="getUnits"  dispWidth="220"/>
					<odin:dateEdit property="sj2" label="下乡劳动开始年月" format="Ym"></odin:dateEdit>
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
					<odin:hidden property="sj"/>

				
			</odin:groupBox></td>
		</tr>
	</table>
	
	
			<div id="faimlyinfo">
   	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa020" codeType="IFA020"></odin:gridSelectColJs>
	
		<odin:editgrid property="grid1" title="社保信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="782" height="350" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aae002"/>
		  <odin:gridDataCol name="aab001"/>
		  <odin:gridDataCol name="aab004"/>
		  <odin:gridDataCol name="aic020"/>
		  <odin:gridDataCol name="aae023"/>
		  <odin:gridDataCol name="aae058" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn  header="人员编码"  dataIndex="aac001" hidden="true"/> 
		  <odin:gridColumn  header="业务期"  dataIndex="aae002"  editor="text" edited="false" width="80"/>  	 
		  <odin:gridColumn  header="单位编码"  dataIndex="aab001" edited="false" width="80"/>
		  <odin:gridColumn  header="单位名称"  dataIndex="aab004"  editor="text" edited="false" width="140"/>
		  <odin:gridColumn  header="人员缴费基数"  dataIndex="aic020"  editor="text" edited="false" width="100"/>
		  <odin:gridColumn  header="个人应缴划账金额"  dataIndex="aae023"  editor="text" edited="false" width="100"/>
		  <odin:gridColumn  header="总金额"  dataIndex="aae058"  editor="text" edited="false" width="140" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		
		
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		</div>
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){

	 
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

