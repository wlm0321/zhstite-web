<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>欠费单位黑名单管理</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DataOfArrearageUnitCL.js"></script>
 <script type="text/javascript" src="getOrgPersonStub.js"></script>  
 <script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window> 
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/dataofarrearageunitcl/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/> 
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	
	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">	<tr> 
				 <odin:select property="aae100" label="有效标志" codeType="AAE100" value="1" required="true"/> 
				 <odin:hidden property="aaz001_bs"  /> 
			</tr>  
		</table>
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="520"/>
		   </tr>
	    </table>
    </odin:groupBox>
     
<%--   <odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="单位欠费人员明细数据导出" handler="expBank" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>    --%>
     
  <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs> 
  <odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs> 
  
  <odin:editgrid property="grid1" title="单位欠费数据" width="784" height="400" topBarId="myToolBar1" 
  bbarId="pagetoolbar" forceNoScroll="false" pageSize="100" autoFill="true"  >
<odin:gridJsonDataModel>
  			<odin:gridDataCol name="check"/>
  			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aab030" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aae035" />
			<odin:gridDataCol name="aae160" />    
			<odin:gridDataCol name="aaz001" />  
			<odin:gridDataCol name="swcjsj" />  
			<odin:gridDataCol name="dyclbj" />  
			<odin:gridDataCol name="aae036" />  
			<odin:gridDataCol name="prseno" /> 
			<odin:gridDataCol name="aae100"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  			<odin:gridRowNumColumn />
  			<odin:gridColumn  header="选择"  dataIndex="check"  gridName="grid1" editor="checkbox" width="40" edited="true"  />
 		 	<odin:gridColumn header="单位编码" width="80" dataIndex="aab001" edited="false" />
			<odin:gridColumn header="单位税号" dataIndex="aab030" edited="false" hidden="true"/>
			<odin:gridColumn header="单位名称" width="200" dataIndex="aab004" edited="false" />
			<odin:gridColumn header="险种" dataIndex="aae140"width="80" editor="select" codeType="AAE140" edited="false" />
			<odin:gridColumn header="暂停时间" dataIndex="aae035" width="80"  editor="text"  edited="false"/>
			<odin:gridColumn header="暂停原因" dataIndex="aae160" width="80"  editor="text" edited="false"/>  
			<odin:gridColumn header="单位内码"  dataIndex="aaz001" edited="true" hidden="true"/> 
			<odin:gridColumn header="税务催缴时间" dataIndex="swcjsj" width="80"  editor="text" hidden="true" edited="false"/>
			<odin:gridColumn header="超过催缴时间待遇时间处理标记" dataIndex="dyclbj" width="80"  hidden="true" editor="text" edited="false"/>
			<odin:gridColumn header="恢复时间" dataIndex="aae036" width="80"  editor="text"  edited="true"/>
			<odin:gridColumn  dataIndex="prseno" width="80"  editor="text" hidden="true"/>
			<odin:gridColumn header="有效标志" dataIndex="aae100" width="80" codeType="AAE100" editor="select" edited="true"  isLast="true"/> 
			</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
 </odin:editgrid>
   

</odin:form>
</odin:base>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
	
   }
   );
</script>
</html>
<tags:SysParam />
<tags:SysCalControl/>


