<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>农村养老缴费查询</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="jbagricquery.js"></script>
<script type="text/javascript" src="acn1infoStub.js"></script>
<script type="text/javascript" src="seleAcn1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/Qmcb/reissue/ListExcelStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
<odin:hidden property="aaz107" /> 
<odin:hidden property="akb020"/> 
<odin:hidden property="aac001"/>
<odin:hidden property="aac003" />
<odin:hidden property="aae135" /> 
<odin:groupBox>
	<table>
		<tr >
			<odin:hidden property="aaz001"/>
			<td colspan="8">
			<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
			</table>
			</td>
		</tr>
		<tr>
			<odin:textEdit property="enc110" label="老农保编号"></odin:textEdit>
			<td><input type="button" value="查询" onclick="sele()"></td>
		<tr>
		<tr>
			<odin:textEdit property="aac003f" label="姓名"></odin:textEdit>
			<odin:textEdit property="eac001f" label="社保编号"></odin:textEdit>
			<odin:textEdit property="aae135f" label="身份证"></odin:textEdit>
		</tr>
	</table>
</odin:groupBox>

<odin:toolBar property="btnToolBar">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>
    <odin:separator />
    <odin:textForToolBar text="" isLast="true"></odin:textForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridWithPagingTool  property="grid1"  title="农保人员缴费信息" width="783" height="436" topToolBar="btnToolBar" 
	pageSize="500" url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
		 <odin:gridDataCol name="enc110"/>
	    <odin:gridDataCol name="aae022"/>
 		<odin:gridDataCol name="aae024"/>	     
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae140"/>
        <odin:gridDataCol name="aaz001" />
        <odin:gridDataCol name="aab004"/>  
        <odin:gridDataCol name="eae045"/>  
	  	<odin:gridDataCol name="eae046" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="农保编号" dataIndex="enc110"  width="50"  /> 
    	 <odin:gridColumn  header="个人应缴金额" dataIndex="aae022"  width="50"  /> 	
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024"  width="50" />
	  	<odin:gridColumn  header="总金额" dataIndex="aae058"  width="50"  /> 	
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="50"/>
	    <odin:gridColumn  header="组织ID" width="60" dataIndex="aaz001" edited="false" hidden="true"/>
	    <odin:gridColumn  header="单位名称" width="60" dataIndex="aab004" edited="false" width="100" />
	  	<odin:gridColumn  header="管理费" dataIndex="eae045"  width="50" hidden="true" /> 	
	  	<odin:gridColumn  header="缴费日期" dataIndex="eae046"  width="50" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:base>
</body>
</html>
<tags:SysParam/>

