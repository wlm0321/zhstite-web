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
<script type="text/javascript" src="getErz001Stub.js"></script>
<script type="text/javascript" src="insurereg.js"></script>
<script type="text/javascript" src="sycheckaaz001Stub.js"></script>
<script type="text/javascript" src="searchpersonStub.js"></script>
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
<odin:form  action="/com/insigma/siis/local/module/ruralmgmt/insurereg/SaveAction.do?method=save" method="post">
<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>
<odin:groupBox title="录入标志 ">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
			   <tr>
			   		<odin:textEdit property="erz002" label="档案编号" size="100" ></odin:textEdit>
			   		<!--<odin:textEdit property="erz003" label="入录时间(如:20170701)"></odin:textEdit>
			   		<odin:select property="erz001" label="类型" codeType="ERZ001" ></odin:select>
			   --></tr>
		    </table>
	    </odin:groupBox>
<!--<odin:gridSelectColJs name="aae140" codeType="AAe140"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" autoFill="false" rowDbClick="doDbClick"
url="/common/pageQueryAction.do?method=query"
 title="缴费明细" collapsible="false" width="785" height="200">
	<odin:gridJsonDataModel>

  		<odin:gridDataCol name="aae140" />
  		<odin:gridDataCol name="aae022" />  
  		<odin:gridDataCol name="aae024" />
  		<odin:gridDataCol name="aae058" /> 
  		<odin:gridDataCol name="eae045" />  
  		<odin:gridDataCol name="eae046" /> 
  		<odin:gridDataCol name="aae002" /> 
  		<odin:gridDataCol name="enc110" isLast="true"/> 	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
  		<odin:gridColumn  header="险种" dataIndex="aae140" width="100" codeType="AAE140"  editor="select"/>
  		<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" width="100"/>
  		<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" width="100"/>
  		<odin:gridColumn  header="总金额" dataIndex="aae058" width="100"/>
  		<odin:gridColumn  header="管理费" dataIndex="eae045" width="100"/>
  		<odin:gridColumn  header="缴费日期" dataIndex="eae046" width="100"/>
  		<odin:gridColumn  header="费款所属期" dataIndex="aae002" width="100"/>
  		<odin:gridColumn  header="老农保手册" dataIndex="enc110" width="100"  isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]
    	}
	</odin:gridJsonData>		
</odin:editgrid>	    
	    
--><odin:hidden property="aac003" />
<odin:hidden property="aac001" />
<odin:hidden property="aac006" />
<odin:hidden property="aaz001_1" />
<odin:hidden property="aae035" />

<odin:hidden property="eac001" />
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



