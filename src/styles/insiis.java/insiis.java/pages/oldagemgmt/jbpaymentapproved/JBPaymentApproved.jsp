<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保缴费核定</title>
<odin:head></odin:head>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="JBPaymentApproved.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="checkAc43Aae140Stub.js"></script>
<script type="text/javascript" src="PcheckAc43Aae140Stub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbpaymentapproved/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="确定(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	
	<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="orgSucc" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
				</table>
</odin:groupBox>

<table>
 <tr>
<odin:hidden property="aab004_1" />
<odin:hidden property="aab001_1" />
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae140"/>
<odin:hidden property="aaa121"/>
<odin:hidden property="aaz002"/>
<odin:hidden property="aae003"/>
<odin:hidden property="aae001"/>
<odin:hidden property="aac008"/>
	
	<odin:hidden property="aab004"/>
	
	  </tr>			    		   			    		   
				</table>
		
			
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac009" codeType="AAC009"></odin:gridSelectColJs>
	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
 
	<odin:buttonForToolBar text="导出人员明细EXCEL" isLast="true" handler="expMyExcelML" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
		        
	</odin:toolBar>
	<odin:editgrid property="grid" title="参保人员" isFirstLoadData="false" autoFill="false"  forceNoScroll="false" width="800" height="360"  beforeedit="filter" afteredit="aftereditor" topBarId="myToolBar1">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="eaa082"></odin:gridDataCol>
			<odin:gridDataCol name="eaa083"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aac009"></odin:gridDataCol>
			<odin:gridDataCol name="aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="aaz159"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aae035"></odin:gridDataCol>
			<odin:gridDataCol name="aae180_upper" />
	 		<odin:gridDataCol name="aae180_lower" />
	 			<odin:gridDataCol name="aae140" />
	 			<odin:gridDataCol name="aac008" />
	 				<odin:gridDataCol name="aab033" />
	 					<odin:gridDataCol name="eac066" />
	 						<odin:gridDataCol name="aac013" />
	 						<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check" width="40"  editor="checkbox" edited="true"/>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"  edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="50" editor="select" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" width="80" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac009"  header="户口性质" editor="select" codeType="AAC009" width="60"></odin:gridColumn>
			<odin:gridEditColumn dataIndex="eaa082" header="居保开始年月" hidden="true" edited="true" editor="number" width="100" maxLength="6"></odin:gridEditColumn>
			<odin:gridEditColumn dataIndex="eaa083" header="居保结束年月" hidden="true" edited="true" editor="number" width="100" maxLength="6"></odin:gridEditColumn>
			<odin:gridColumn dataIndex="aaz001" hidden="true" header="单位ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz157" hidden="true" header="人员保险明细ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz159" hidden="true" header="人员参保ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" hidden="true" header="险种类型" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab033" hidden="true" header="征收方式" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac066" hidden="true" header="参保身份" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac013" hidden="true" header="用工形式" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="ezd001" hidden="true" header="特殊标志" width="60"></odin:gridColumn>
			<odin:gridEditColumn  editorId="aaz289_filter"  dataIndex="aaz289" header="缴费档次" codeType="AAZ289" edited="false" width="140" editor="select"    ></odin:gridEditColumn>
			<odin:gridColumn   header="缴费基数" width="80" dataIndex="aic020" editor="number" edited="true" />
			<odin:gridColumn   header="所属年份" width="100" dataIndex="aae035" editor="number" edited="true" />
			<odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true" hidden="true"/>
 	 		<odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){			
	document.all.aae140.value = MDParam.param1;
	document.all.aaa121.value = "A20069";
	time();
});

</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

