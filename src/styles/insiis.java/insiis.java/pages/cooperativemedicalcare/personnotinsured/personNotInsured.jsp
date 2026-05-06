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
<script type="text/javascript" src="personNotInsured.js"></script>
<script type="text/javascript" src="getAcn2ByAcc001Stub.js"></script>
<script type="text/javascript" src="opinionOrganizationStub.js"></script>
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
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/personnotinsured/SaveAction.do?method=save" method="post">


<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>



<!--<odin:groupBox title="变动信息">-->
<!--	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   -->
<!--	   <tr>-->
<!--	     <odin:select property="eac136" label="不参合保原因" codeType="EAC136" editor="false"   onchange="filterAae160" />  -->
<!--		 -->
<!--		 </tr>-->
<!--	   			     		   -->
<!--	</table>-->
<!--</odin:groupBox>	-->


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
<!-- 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>-->
<!-- 			<odin:separator/>-->
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
		</odin:toolBar>
		
		<odin:editgrid property="list"  bbarId="pageToolBar" title="查询结果"  pageSize="50" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			      <odin:gridDataCol name="check"/>
			
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />	
				
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				<odin:gridDataCol name="eac132"></odin:gridDataCol>
				<odin:gridDataCol name="eaz088"></odin:gridDataCol>
				<odin:gridDataCol name="eaz079"></odin:gridDataCol>
				<odin:gridDataCol name="aaa156"></odin:gridDataCol>
				<odin:gridDataCol name="aae006"></odin:gridDataCol>
				<odin:gridDataCol name="aae005"></odin:gridDataCol>
				<odin:gridDataCol name="aae013"></odin:gridDataCol>
				<odin:gridDataCol name="eac136" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="30"/>
		 		<odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check" editor="checkbox"  edited="true"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="55"  hidden="true"/>
		 		<odin:gridColumn  header="单位内码" dataIndex="aaz001" width="55"  hidden="true"/>
		 		
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="60"></odin:gridColumn>
		 		<odin:gridColumn header="性别" dataIndex="aac004" editor="select" width="60" codeType="AAC004" ></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="组" dataIndex="eac132" width="60"></odin:gridColumn>
		 		<odin:gridColumn header="户号" dataIndex="eaz088" width="60"></odin:gridColumn>
		 		<odin:gridColumn header="户别（户籍）" dataIndex="eaz079" width="80" codeType="EAZ079" ></odin:gridColumn>
		 		<odin:gridColumn header="与户主关系" dataIndex="aaa156" width="60" codeType="AAA156" ></odin:gridColumn>
		 		<odin:gridColumn header="地址" dataIndex="aae006" width="60"></odin:gridColumn>
		 		<odin:gridColumn header="电话" dataIndex="aae005" width="60" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="备注" dataIndex="aae013" width="120" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="不参合保原因" dataIndex="eac136" width="120" editor="select" codeType="EAC136" isLast="true"></odin:gridColumn>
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

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


