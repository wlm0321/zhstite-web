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
</head>
<body>
<odin:base>
<script type="text/javascript" src="BatchInsureTerminate.js"></script>
<script type="text/javascript" src="getInsureTypeStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="getAac001FromExcuteExcelStub.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<tags:ShortcutKey/>
<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/batchinsureterminate/SaveAction.do?method=save"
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
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query" iconCls="iconToolBarBtnQuery" />
		<odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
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
	<odin:groupBox title="变动信息">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			<tr>
			<odin:select property="aac050" label="变动类型" codeType="AAC050"
					filter="(aaa102>=20 and aaa102<30)" value="22" readonly="true" disabled="true" required="true"
					onchange="filterAae160" />
				<odin:select property="aae160" label="变动原因" value="221" codeType="AAE160"
					filter="(aaa102>=200 and aaa102<=300)" required="true" />
				<odin:dateEdit property="aae035" label="缴费截止日期" onchange="changeAae035(this)" required="true" />
			</tr>
			<tr>
				<odin:select property="aae140" label="险种类型" codeType="AAE140" required="true" onchange="changeInsure"/>
				<td nowrap="nowrap"><odin:checkbox label="退费" property="backMoney" onclick="changeBackMoney()" /></td> 
				<odin:hidden property="check" value="false"/>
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
	<odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
	<odin:editgrid title="人员险种信息"  property="ab02" width="782" height="330"
		autoFill="false" beforeedit="filterAaz289_grid">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae180" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="error" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="ab02" width="50" dataIndex="check"
				editor="checkbox" edited="true" />
			<odin:gridColumn id="yes" header="险种类型" width="80"
				dataIndex="aae140" editor="select" edited="false" />
			<odin:gridColumn header="姓名" width="80" dataIndex="aac003"
				editor="text" edited="false" edited="false" />
			<odin:gridColumn header="身份证" width="150" dataIndex="aae135"
				editor="text" edited="false" edited="false" />
			<odin:gridColumn header="参保时间" width="100" dataIndex="aae030"
				edited="false" />
			<odin:gridColumn header="缴费基数" width="80" dataIndex="aae180"
				edited="false" />
			<odin:gridColumn header="险种明细ID" hidden="true" width="100" 
				dataIndex="aaz157" edited="false" />
			<odin:gridColumn header="人员参保关系ID" hidden="true" width="100"
				dataIndex="aaz159" edited="false" />
			<odin:gridColumn header="人员ID" hidden="true" width="120" dataIndex="aac001"
				 edited="false" />
			<odin:gridColumn header="征收方式" width="200" dataIndex="aab033"
				editor="select" edited="false"/>
			<odin:gridColumn header="缴费比例" width="200" dataIndex="aaz289"
				editor="select" edited="false" />
			<odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
</odin:form>	
</odin:base>
<script>
	Ext.onReady(function(){		
	    insertAae035();	
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


