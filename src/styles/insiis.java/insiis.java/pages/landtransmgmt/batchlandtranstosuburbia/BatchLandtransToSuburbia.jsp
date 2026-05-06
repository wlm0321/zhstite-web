<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>批量土地流转转城乡居民养老</title>
<odin:head/>
<script type="text/javascript" src="BatchLandtransToSuburbia.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="loadInsureInfoStub.js"></script>
<script type="text/javascript" src="corpInfoSearchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/batchlandtranstosuburbia/SaveAction.do?method=save" method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="计算(<U>J</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
	<br><table><tr><td height="8"></td></tr></table>
	<table width="100%">
	<tr>
		<td>
			<odin:groupBox title="搜索信息">
				<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="orgSucc" selectFailure="orgSearch"/>
					</tr>
				</table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td>
			<odin:groupBox title="变动信息">
					<table border="0" id="myform4" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:hidden property="aaz001s" />
							<odin:textIconEdit property="eab001s" label="单位编码"
								iconClick="openCopInfoQuerys" onchange="eab001sChange()" />
							<odin:textEdit property="aae044s" label="单位名称" />
						</tr>
						<tr>
							<odin:hidden property="eac059" value="7004" />
							<odin:select property="eac060" label="变动类型" codeType="EAC060"
								required="true"></odin:select>
							<odin:dateEdit property="eac061" label="变动年月" format="Ym"
								required="true"></odin:dateEdit>
						</tr>
						<tr>
							<odin:textEdit property="aae013" label="备注" colspan="6"
								width="600" />
						</tr>
					</table>
			</odin:groupBox>
		</td>
	</tr>
</table>
	<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
	<odin:editgrid property="grid" title="土地流转人员列表" width="780" height="340" autoFill="false">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aaz159"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eac070"/>
				<odin:gridDataCol name="aae019"/>
				<odin:gridDataCol name="aae239"/>
				<odin:gridDataCol name="eac046"/>
				<odin:gridDataCol name="ezz001"/>
				<odin:gridDataCol name="ezz002" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>
				<odin:gridColumn header="selectall" gridName="grid" dataIndex="check" width="40"  editor="checkbox" edited="true"/>
				<odin:gridColumn header="人员ID" hidden="true" dataIndex="aac001" />
				<odin:gridColumn header="参保ID" hidden="true" dataIndex="aaz159" />
				<odin:gridColumn header="社保编码" width="80" dataIndex="eac001" />
				<odin:gridColumn header="姓名" width="60" dataIndex="aac003" />
				<odin:gridColumn header="身份证" width="160" dataIndex="aae135" />
				<odin:gridColumn header="待遇状态" width="60" dataIndex="eac070" editor="select"/>
				<odin:gridColumn header="本金" width="60" dataIndex="aae019" />
				<odin:gridColumn header="利息" width="60" dataIndex="aae239" />
				<odin:gridColumn header="总金额" width="60" dataIndex="eac046" />
				<odin:gridColumn header="扣发月数" width="60" dataIndex="ezz001" />
				<odin:gridColumn header="扣发金额" width="60" dataIndex="ezz002" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{data:[]}
		</odin:gridJsonData>		
	</odin:editgrid>
<br><br>
</odin:form>
<script>
		Ext.onReady(function(){		
			odin.loadDataForSelectStore('eac060','EAC060',document.all.eac059.value,null);
			document.all.eab001s.value = '4010020001';
			eab001sChange();
		});
</script>
</odin:base>
</body>
</html>

