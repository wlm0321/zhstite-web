<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="getAbnormalInfoStub.js"></script>
<script type="text/javascript" src="treatmentrecover.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query" iconCls="iconToolBarBtnQuery"/>	
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/treatmentcover/SaveRecoverAction.do?method=saveRecover" method="post">
<table width="100%">

 <tr valign="top">
         <td>
         <!--     <div style="display:none">  -->
         <div style="">
			<odin:groupBox title="查询条件">
				<table border="0" id="yw" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />			
				   <tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="554" selectFailure="orgSearch" />
					</tr>		
	  			   <tr>
	  					<odin:dateEdit property="aae035" label="待遇暂停日期" format="Ymd" ></odin:dateEdit>
				   </tr>
				</table>
			</odin:groupBox>
			</div>
        </td>
   </tr>
</table>


<odin:editgrid property="ab01" topBarId="myToolBar1"  title="单位信息" width="780" height="350" afteredit="checkrow" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aab030" />  
  <odin:gridDataCol name="aae035"/>
  <odin:gridDataCol name="aae160"/>
  <odin:gridDataCol name="aae036"/>
  <odin:gridDataCol name="aae161" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ab01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" hidden="false"/>
  <odin:gridColumn  header="单位内码" dataIndex="aaz001" width="60" edited="false" hidden="true"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="160" edited="false" />
  <odin:gridColumn  header="税号"  dataIndex="aab030" width="120" edited="false"/>
  <odin:gridColumn  header="暂停日期" dataIndex="aae035" width="80" edited="false"/>
  <odin:gridColumn  header="暂停原因" dataIndex="aae160" width="110" edited="true" editor="text" />
  <odin:gridColumn  header="恢复日期" dataIndex="aae036" width="80" edited="true" editor="text"/>
  <odin:gridColumn  header="恢复原因" dataIndex="aae161" width="110" edited="true" editor="text" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){	
		var date=SysParam.sysdate;
		document.all.aae035.value = date.format("Ymd");
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

