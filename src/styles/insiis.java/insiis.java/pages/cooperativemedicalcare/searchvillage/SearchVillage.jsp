<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="SearchVillage.js"></script>

<tags:ShortcutKey />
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
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/personnotinsured/SaveAction.do?method=save" method="post">


<odin:groupBox title="查询条件">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="aab301" label="区" codeType="AAB301" filter="aaa102 in ('330402','330403','330411')" onchange="setEac130();"></odin:select>
					<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" onchange="doQuery" ></odin:select>
			   </tr>
		    </table>
	    </odin:groupBox>
<odin:hidden property="aac001"/>



<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic030" codeType="eic030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic031" codeType="eic031" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae011" codeType="aae011" ></odin:gridSelectColJs> 
		
		<odin:gridSelectColJs name="eac136" codeType="EAC136" ></odin:gridSelectColJs> 
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:editgrid property="grid"  title="查询结果"  pageSize="1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
				<odin:gridDataCol name="aaa102" />
				<odin:gridDataCol name="aaa103" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="10"/>
		 		<odin:gridColumn header="编码" dataIndex="aaa102" width="120"  editor="text"></odin:gridColumn>
		 		<odin:gridColumn header="村名" dataIndex="aaa103" width="120"  isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
				}
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
<script>

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


