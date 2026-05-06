<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>财政到账</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FinanArrival.js"></script>
<script type="text/javascript" src="getFinanceBills0554Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/financemgmt/finanarrival/SaveAction.do?method=save" method="post">
	   <table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="getFinanceBillInfo"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="财政交款通知书查询">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				 <odin:dateEdit property="start" label="开始时间" required="true" format="Ymd"/>
				 <odin:dateEdit property="end"   label="结束时间" required="true" format="Ymd"/>
		    </table>	       
		</odin:groupBox>
		<div id="div_grid1"></div>
		<odin:toolBar property="myToolBar">
		  <odin:separator />
		  <odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
		  <odin:separator />
		  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
		</odin:toolBar>   

        <odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
		<odin:editgrid property="billgrid" title="财政交款信息" width="784" height="360"
			autoFill="true" forceNoScroll="false" applyTo="div_grid1" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="eaz108"/>
				<odin:gridDataCol name="eaz101"/>
				<odin:gridDataCol name="eaz105"/>
				<odin:gridDataCol name="eaz106"/>
				<odin:gridDataCol name="aae036"/>			
				<odin:gridDataCol name="aae079" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="30" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn header="财务流水号" width="60"
					dataIndex="ead001"  edited="false" editor="text"/>	
				<odin:gridColumn id="yes" header="通知书id" width="60"
					dataIndex="eaz108"  edited="false" editor="text"/>
				<odin:gridColumn header="项目名称" width="80"
					dataIndex="eaz101"  edited="false" editor="text"/>	
				<odin:gridColumn header="交款人" width="80"
					dataIndex="eaz105"  edited="false" editor="text"/>	
				<odin:gridColumn  header="金额" width="80"
					dataIndex="eaz106"  edited="false"/>
				<odin:gridColumn  header="通知书日期" width="80"
					dataIndex="aae036"  edited="false"/>				
				<odin:gridColumn header="到账时间" width="80"
					dataIndex="aae079"  edited="false" editor="text" isLast="true"/>				
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
		</odin:form>
		<script>

/** 首次载入列表数据开始 */
Ext.onReady(function(){
	initPage();
});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

