<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>接口数据导出</title>
<odin:head/>
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
	var userid="<%=userid%>";
</script>
<script type="text/javascript" src="InterfaceDataExport.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window> 

</head>
<body>
<odin:MDParam/>
<odin:base><odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>

	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="查询区" />
		<odin:fill />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="doQuery"
			iconCls="iconToolBarBtnQuery" />
		<odin:buttonForToolBar isLast="true" text="重置(<U>C</U>)"
			handler="doClear" iconCls="iconToolBarBtnClearall" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
<odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="银行数据导出" handler="expBank" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc142" codeType="HKC142" ></odin:gridSelectColJs>
	<odin:editgrid property="grid1" topBarId="myToolBar1"
		bbarId="pagetoolbar" title="没银行接口信息人员" width="768" height="250"
		autoFill="false" pageSize="20" isFirstLoadData="true"  
		forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			
			<odin:gridDataCol name="eab009" />
			<odin:gridDataCol name="eab030" />
			<odin:gridDataCol name="aac003s" />
			<odin:gridDataCol name="aac001s" />
			<odin:gridDataCol name="aae135s" />
			<odin:gridDataCol name="hkc142" />
			<odin:gridDataCol name="aac001b" />
			<odin:gridDataCol name="aae135b" />
			<odin:gridDataCol name="aae217" />
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae010" />
			<odin:gridDataCol name="hkc200" />
			<odin:gridDataCol name="aac003b" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn width="40" dataIndex="check" gridName="grid1"
				header="selectall" editor="checkbox" edited="true" />
			<odin:gridColumn header="镇/街道" dataIndex="eab009" width="70" codeType="EAB009"  editor="select" dataIndex="eab009" />
			<odin:gridColumn header="村/社区" dataIndex="eab030" width="100" codeType="EAB030"  editor="select" dataIndex="eab030" />
			<odin:gridColumn header="户主" dataIndex="aac003s" width="70" />
			<odin:gridColumn header="户主身份证" dataIndex="aae135s" width="150" />
			<odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
			<odin:gridColumn header="家庭成员" dataIndex="aac003b" width="70" />
			<odin:gridColumn header="成员身份证" dataIndex="aae135b" width="150" />
			<odin:gridColumn header="低保补助账号" dataIndex="aae010" width="150" />
			<odin:gridColumn header="户名" dataIndex="hkc200" width="150" />
			<odin:gridColumn header="开户行" dataIndex="aae008" width="150" />
			<odin:gridColumn header="分流时间" dataIndex="aae217" width="100" />
			<odin:gridColumn header="户主id" dataIndex="aac001s" width="80"  hidden="true" />
			<odin:gridColumn header="成员id" dataIndex="aac001b" width="80"  hidden="true" />
			<odin:gridColumn header="hkc001" dataIndex="hkc001" width="100" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>
	</odin:editgrid>
	
<odin:toolBar property="myToolBar2">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="住房数据导出" handler="expHousing" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
	<odin:editgrid property="grid2" topBarId="myToolBar2"
		bbarId="pagetoolbar" title="没住房接口信息人员" width="768" height="250"
		autoFill="false" pageSize="20" isFirstLoadData="true"  
		forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			
				<odin:gridDataCol name="eab009" />
			<odin:gridDataCol name="eab030" />
			<odin:gridDataCol name="aac003s" />
			<odin:gridDataCol name="aac001s" />
			<odin:gridDataCol name="aae135s" />
			<odin:gridDataCol name="hkc142" />
			<odin:gridDataCol name="aac001b" />
			<odin:gridDataCol name="aae135b" />
			<odin:gridDataCol name="aae217" />
			<odin:gridDataCol name="aac003b" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn width="40" dataIndex="check" gridName="grid1"
				header="selectall" editor="checkbox" edited="true" />
			<odin:gridColumn header="镇/街道" dataIndex="eab009" width="70" codeType="EAB009"  editor="select" dataIndex="eab009" />
			<odin:gridColumn header="村/社区" dataIndex="eab030" width="100" codeType="EAB030"  editor="select" dataIndex="eab030" />
			<odin:gridColumn header="户主" dataIndex="aac003s" width="70" />
			<odin:gridColumn header="户主身份证" dataIndex="aae135s" width="150" />
			<odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
			<odin:gridColumn header="家庭成员" dataIndex="aac003b" width="70" />
			<odin:gridColumn header="成员身份证" dataIndex="aae135b" width="150" />
			<odin:gridColumn header="分流时间" dataIndex="aae217" width="100" />
			<odin:gridColumn header="户主id" dataIndex="aac001s" width="80"  hidden="true" />
			<odin:gridColumn header="成员id" dataIndex="aac001b" width="80"  hidden="true" />
			<odin:gridColumn header="hkc001" dataIndex="hkc001" width="100" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>
	</odin:editgrid>
	<odin:toolBar property="myToolBar3">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="车管数据导出" handler="expCar" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
	<odin:editgrid property="grid3" topBarId="myToolBar3"
		bbarId="pagetoolbar" title="没车管接口信息人员" width="768" height="250"
		autoFill="false" pageSize="20" isFirstLoadData="true"  
		forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			
			<odin:gridDataCol name="eab009" />
			<odin:gridDataCol name="eab030" />
			<odin:gridDataCol name="aac003s" />
			<odin:gridDataCol name="aac001s" />
			<odin:gridDataCol name="aae135s" />
			<odin:gridDataCol name="hkc142" />
			<odin:gridDataCol name="aac001b" />
			<odin:gridDataCol name="aae135b" />
			<odin:gridDataCol name="aae217" />
			<odin:gridDataCol name="aac003b" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn width="40" dataIndex="check" gridName="grid1"
				header="selectall" editor="checkbox" edited="true" />
			<odin:gridColumn header="镇/街道" dataIndex="eab009" width="70" codeType="EAB009"  editor="select" dataIndex="eab009" />
			<odin:gridColumn header="村/社区" dataIndex="eab030" width="100" codeType="EAB030"  editor="select" dataIndex="eab030" />
			<odin:gridColumn header="户主" dataIndex="aac003s" width="70" />
			<odin:gridColumn header="户主身份证" dataIndex="aae135s" width="150" />
			<odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
			<odin:gridColumn header="家庭成员" dataIndex="aac003b" width="70" />
			<odin:gridColumn header="成员身份证" dataIndex="aae135b" width="150" />
			<odin:gridColumn header="分流时间" dataIndex="aae217" width="100" />
			<odin:gridColumn header="户主id" dataIndex="aac001s" width="80"  hidden="true" />
			<odin:gridColumn header="成员id" dataIndex="aac001b" width="80"  hidden="true" />
			<odin:gridColumn header="hkc001" dataIndex="hkc001" width="100" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>
	</odin:editgrid>
	
		<odin:toolBar property="myToolBar4">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="地税数据导出" handler="expLandTax" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
	<odin:editgrid property="grid4" topBarId="myToolBar4"
		bbarId="pagetoolbar" title="没地税接口信息人员" width="768" height="250"
		autoFill="false" pageSize="20" isFirstLoadData="true"  
		forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			
			<odin:gridDataCol name="eab009" />
			<odin:gridDataCol name="eab030" />
			<odin:gridDataCol name="aac003s" />
			<odin:gridDataCol name="aac001s" />
			<odin:gridDataCol name="aae135s" />
			<odin:gridDataCol name="hkc142" />
			<odin:gridDataCol name="aac001b" />
			<odin:gridDataCol name="aae135b" />
			<odin:gridDataCol name="aae217" />
			<odin:gridDataCol name="aac003b" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn width="40" dataIndex="check" gridName="grid1"
				header="selectall" editor="checkbox" edited="true" />
			<odin:gridColumn header="镇/街道" dataIndex="eab009" width="70" codeType="EAB009"  editor="select" dataIndex="eab009" />
			<odin:gridColumn header="村/社区" dataIndex="eab030" width="100" codeType="EAB030"  editor="select" dataIndex="eab030" />
			<odin:gridColumn header="户主" dataIndex="aac003s" width="70" />
			<odin:gridColumn header="户主身份证" dataIndex="aae135s" width="150" />
			<odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
			<odin:gridColumn header="家庭成员" dataIndex="aac003b" width="70" />
			<odin:gridColumn header="成员身份证" dataIndex="aae135b" width="150" />
			<odin:gridColumn header="分流时间" dataIndex="aae217" width="100" />
			<odin:gridColumn header="户主id" dataIndex="aac001s" width="80"  hidden="true" />
			<odin:gridColumn header="成员id" dataIndex="aac001b" width="80"  hidden="true" />
			<odin:gridColumn header="hkc001" dataIndex="hkc001" width="100" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
<script>
	Ext.onReady(function(){
		doQuery();
	});
</script>
</body>
</html>

