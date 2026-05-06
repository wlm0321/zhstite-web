<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retrivePersonStub.js"></script>
<script type="text/javascript" src="BenefitBatchPause.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休欠费批量中断</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitbatchpause/SaveAction.do?method=save" method="post">
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><table><tr><td height="8"></td></tr></table>
<tags:SysParam/>
<odin:hidden property="gridAac001"/> 
</odin:form>

<table width="100%" align="center" >  
	<tr>
		<td>
			<odin:groupBox title="查询条件">
			<table width="100%"  cellpadding="0" cellspacing="0" >
			<odin:tabLayOut/>  
			   <tr>
	           		<odin:textEdit property="aae002" label="退休办理年月" />
		   			<td>
						<odin:button text="查 询" handler="retrivePersonInfo"/>
					</td>
					<td></td><td></td>
					<td></td>
			   </tr>			    		   			    		   
			</table>
			</odin:groupBox>
	   </td>	
	</tr>   
	<tr>
		<td colspan="6">
			<odin:gridSelectColJs name="aic161" codeType="AIC161"></odin:gridSelectColJs>
			<odin:editgrid property="gridItem"  title="待遇信息" width="770" autoFill="false" height="380">
			<odin:gridDataModel>
			  <odin:gridDataCol name="flag" />
			  <odin:gridDataCol name="aac001" />
			  <odin:gridDataCol name="eac001" />
			  <odin:gridDataCol name="aac003" />
			  <odin:gridDataCol name="aae135" />
			  <odin:gridDataCol name="aic161" /> 
			  <odin:gridDataCol name="aic162" /> 
			  <odin:gridDataCol name="aaz159" />  
			  <odin:gridDataCol name="eae007" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridRowNumColumn />
			  <odin:gridColumn  header="selectall" gridName="gridItem"  dataIndex="flag" width="30" edited="true" editor="checkbox" />
			  <odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
			  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="80"/>
			  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
			  <odin:gridColumn  header="证件号码" dataIndex="aae135" width="100"/>
			  <odin:gridColumn  header="离退休类别" dataIndex="aic161" codeType="AIC161" edited="false" editor="select" width="80"/>
			  <odin:gridColumn  header="离退休日期" dataIndex="aic162" width="100"/>
			  <odin:gridColumn  header="" dataIndex="aaz159" width="10" hidden="true"/>
			  <odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80" isLast="true"/>
			</odin:gridColumnModel> 
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>		
			</odin:editgrid>   
		</td>
	</tr>
</table>
 
<script>

	Ext.onReady(function(){
		document.all.aae002.value=Date.addMonthYM(SysParam.pjym,-1);	 
 	});

</script> 	
 
</odin:base>
</body>
</html>
<tags:SysCalControl/>

