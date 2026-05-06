<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BatchInsureAdd.js"></script>
<script type="text/javascript" src="getInsureTypeStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="getAae180ByPayBaseControlStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="getAac001FromExcuteExcelStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="getAae180ByAaz001Stub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>

<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/batchinsureadd/SaveAction.do?method=save"
		method="post">
	<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
   </table>
        <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
			<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:keyMap property="testAddKey2">
			<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
		</odin:keyMap>
		<odin:groupBox title="单位信息">
			<table border="0" align="center" width="100%" cellpadding="0"
				cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple dispWidth="550"
						selectSuccess="getInsureInfo" selectFailure="orgSearch" />
				</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="险种信息">
			<table width="100%" border="0" cellpadding="0" cellspacing="1">
				<tr>
					<odin:select property="aae140" label="险种类型" codeType="AAE140" onchange="filterAaz289"/>
					<odin:select property="aaz289" label="征缴费率" codeType="AAZ289"
						invalidText=" 征缴费率不能为空"  required="true" onchange="changeAaz289" />
					<odin:select property="aab033" label="征缴方式" codeType="AAB033" required="true" onchange="changeAab033" />
				</tr>
				<tr>
					<odin:textEdit property="aae180" label="缴费基数"   required="true" onchange="changeAae180()" />
					<odin:select property="eac066" label="参保身份" codeType="EAC066"   required="true" onchange="changeEac066"/>
					<odin:dateEdit property="aac033" label="本次参保日期" onchange="changeAac033(this)" format="Y-m-d"/>
				</tr>
				<tr>
					<odin:dateEdit property="eaz036" label="补缴年月"  required="true" format="Ym"/>
					<td><input type="checkbox" name="oldpaybase" onclick="changeOldPayBase()" ><font size="2">基数跟随养老险种&nbsp;</font></td>  
					<td><input type="checkbox" name="medicalpaybase"  onclick="changeMedicalPayBase()" ><font size="2">基数跟随医保险种&nbsp;</font></td>  
				</tr>				
			</table>
		</odin:groupBox>

		<odin:groupBox title="盘片导入(请先确定要减少的险种，否则盘片导入后改变险种没有效果)(盘片格式<姓名> <身份证>)">
			<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
			   </tr>			    		   
			</table>
		</odin:groupBox>

		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa153" codeType="AAA153"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
		<odin:editgrid property="ab02" width="782" height="330" title="人员险种信息"
			autoFill="false" beforeedit="filterAaz289_grid">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac033" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac066" />
				<odin:gridDataCol name="aae180" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="aac013" />
				<odin:gridDataCol name="aaz159" />
				<odin:gridDataCol name="eaz036" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="error" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="ab02" width="30" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="险种类型" width="80"
					dataIndex="aae140" editor="select" edited="false" />
				<odin:gridColumn header="姓名" width="70" dataIndex="aac003"
					editor="text" edited="true" edited="false" />
				<odin:gridColumn header="身份证" width="150" dataIndex="aae135"
					editor="text" edited="true" edited="false" />
				<odin:gridColumn header="本次参保日期" width="80" dataIndex="aac033"
					editor="date" edited="true" />
				<odin:gridColumn header="参保身份" width="100" dataIndex="eac066"
					codeType="EAC066" edited="true" editor="select" />
				<odin:gridColumn header="缴费基数" width="70" dataIndex="aae180"
					edited="true" editor="text" />
				<odin:gridColumn header="征缴费率" dataIndex="aaz289"
					codeType="AAZ289" editorId="aaz289_filter" edited="true" editor="select" width="100" />
				<odin:gridColumn header="人员ID" width="50" hidden="true"
					dataIndex="aac001" />
				<odin:gridColumn header="用工形式" width="50" hidden="true" editor="select" dataIndex="aac013" codeType="AAC013" />
				<odin:gridColumn header="人员参保关系ID" width="50" hidden="true"
					dataIndex="aaz159"  />
				<odin:gridColumn header="补缴年月" width="50" hidden="true"
					dataIndex="eaz036"  editor="date" format="Y-m"/>
				<odin:gridColumn header="征收方式" dataIndex="aab033"
					codeType="AAB033" edited="true" editor="select" width="100" />
				<odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
<odin:hidden property="assistanceflag" value="X"/>
<odin:hidden property="payBaseFlag" value="0"/>
	</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
        var date=""+SysParam.opym;
	 	document.all.eaz036.value=date;
	 	insertAac033();
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


