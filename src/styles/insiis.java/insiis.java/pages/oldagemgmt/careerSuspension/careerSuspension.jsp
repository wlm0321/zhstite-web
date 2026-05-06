<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="careerSuspension.js"></script>
<script type="text/javascript" src="seledaiStub.js"></script>
<script type="text/javascript" src="seleYWQStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="30" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/careerSuspension/SaveAction.do?method=save" method="post">
<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>		    		   			    		   
</table>
<odin:groupBox title="单位暂停发放">
<table>
	<tr>
		<odin:textEdit property="ztrs" label="暂停人数" readonly="true"></odin:textEdit>
		<odin:textEdit property="tfje" label="停发金额" readonly="true"></odin:textEdit>
		<odin:dateEdit property="ztny" label="暂停年月" required="true" onchange="setztnyz()"></odin:dateEdit>		
	</tr>
	<tr>
		<odin:textEdit property="wtrs" label="未停人数" readonly="true"></odin:textEdit>	
		<odin:textEdit property="wtfje" label="未停发金额" readonly="true"></odin:textEdit>			
		<odin:hidden property="ztnyz"/>
		<odin:hidden property="aaz001f"/>
	</tr>
</table>
</odin:groupBox>

<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="计算" handler="setValue"  ></odin:buttonForToolBar>
		 		<odin:buttonForToolBar text="全选" handler="seleAll" isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>
<odin:gridSelectColJs name="aic161" codeType="AIC161" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac152" codeType="EAC152" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eic073" codeType="EIC073" ></odin:gridSelectColJs>
<odin:editgrid property="grid1" title="查询结果" bbarId="pagetoolbar" isFirstLoadData="false" autoFill="false" forceNoScroll="false" topBarId="myToolBar"
			width="780" height="470" pageSize="1000" url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	<odin:gridDataCol name="isselect" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aac003" />
	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="aae042" />
	<odin:gridDataCol name="aae019" />
	<odin:gridDataCol name="aic161" />	
	<odin:gridDataCol name="eac152" />
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eic073" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
	<odin:gridColumn  header="个人编号" dataIndex="eac001" width="80"/>
	<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
	<odin:gridColumn  header="身份证" dataIndex="aae135" width="120"/>
	<odin:gridColumn  header="停发时间" dataIndex="aae042" width="80"/>
	<odin:gridColumn  header="停发金额" dataIndex="aae019" width="80"/>
	<odin:gridColumn  header="退休类型" dataIndex="aic161" width="80" editor="select" codeType="AIC161"/>
	<odin:gridColumn  header="人员类别" dataIndex="eac152" width="80" editor="select" codeType="EAC152"/>
	<odin:gridColumn  header="人员id" dataIndex="aac001" width="80" hidden="true"/>
	<odin:gridColumn  header="机关工勤人员" dataIndex="eic073" width="80" editor="select" codeType="EIC073" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
<script>
Ext.onReady(function(){
		time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

