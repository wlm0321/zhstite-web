<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工会互助数据查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="UnionRescueQuery.js"></script>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="输入查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
					<td colspan="4">
					<table>
						<tr>
						<tags:BasicPeopleInfoSimple />
			 			<odin:textEdit property="aac003" label="姓名" />
			 			<odin:textEdit property="aae135" label="身份证" />
			 			<odin:select property="aab301" label="区" codeType="AAB301"
								filter="aaa102 in('330400', '330402', '330411', '330403')"  size="12"/>
			 			</tr>
						</table>
					</td>
			 		</tr>
			 		<tr>
			 		<td colspan="4">
					<table>
						<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="12" required="true" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="12" required="true" onchange="endDate(this)" />
						<odin:textEdit property="aab004" label="工作单位" size="20"/>
						<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
						</tr>
						</table>
					</td>
					</tr>

				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	
<odin:toolBar property="myToolBar1">
	<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" ></odin:buttonForToolBar> 
	<odin:separator />
	<odin:fill></odin:fill>  
	<odin:separator isLast="true"/>
</odin:toolBar>	
	<odin:gridSelectColJs name="aab301" codeType="AAB301" />
	<odin:gridSelectColJs name="eae020" codeType="EAE020" />
	<odin:gridSelectColJs name="aka130" codeType="AKA130" />
	<odin:gridWithPagingTool property="grid1" autoFill="false" title="工会互助数据信息" topToolBar="myToolBar1"
	 url="/common/pageQueryAction.do?method=query" pageSize="50" width="768" height="446" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="ake010" />
			<odin:gridDataCol name="aka130" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aab301" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="akc264" type="float" />
			<odin:gridDataCol name="elc007" type="float" />
			<odin:gridDataCol name="eke050" type="float" />
			<odin:gridDataCol name="ekb065" type="float" />
			<odin:gridDataCol name="ekb066" type="float" />
			<odin:gridDataCol name="aaz107" />
			<odin:gridDataCol name="aae044" />
			<odin:gridDataCol name="ekc005" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="结算日期"  dataIndex="ake010" width="70" edited="false" />
			<odin:gridColumn  header="医疗类别" dataIndex="aka130" editor="select" edited="false" width="80"/>
			<odin:gridColumn  header="姓名" dataIndex="aac003" width="60" edited="false" />
		    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="130" edited="false" />
		  	<odin:gridColumn  header="区" dataIndex="aab301" editor="select" edited="false" width="70"/>
		  	<odin:gridColumn  header="工作单位" dataIndex="aab004" width="160" edited="false" />
		  	<odin:gridColumn  header="总费用"  dataIndex="akc264" width="80" edited="false" />
		  	<odin:gridColumn  header="合计报销金额"  dataIndex="elc007" width="80" edited="false" />
		  	<odin:gridColumn  header="工会互助支付"  dataIndex="eke050" width="80" edited="false" />
		  	<odin:gridColumn  header="个人自负现金"  dataIndex="ekb065" width="80" edited="false" />
		  	<odin:gridColumn  header="个人自费现金"  dataIndex="ekb066" width="80" edited="false" />
		  	<odin:gridColumn  header="医疗机构id"  hidden="true"  dataIndex="aaz107" width="80"/>
		  	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120" edited="false" />
		  	<odin:gridColumn  header="疾病名称" dataIndex="ekc005" width="100" edited="false" isLast="true"/>

		</odin:gridColumnModel>
		<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
	</odin:gridWithPagingTool>

<script type="text/javascript">
Ext.onReady(function(){
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		document.all.ake010_str.value=sysdate;
		document.all.ake010_end.value=sysdate;

});

var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';

</script>

</odin:base>

</body>
</html>

<tags:SysParam />

