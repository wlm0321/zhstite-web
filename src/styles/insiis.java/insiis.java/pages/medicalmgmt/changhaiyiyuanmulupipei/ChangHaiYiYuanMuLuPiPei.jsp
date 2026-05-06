<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>长海医院医保目录管理审核</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据"
	id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="ChangHaiYiYuanMuLuPiPei.js"></script>
<script type="text/javascript" src="saveToDateStub.js"></script>

<body>
<odin:base>

	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/changhaiyiyuanmulupipei/SaveAction.do?method=save"
		method="post">


		<odin:window src="ChangHaiYiYuanMuLuPiPei1.jsp"
			id="ChangHaiYiYuanMuLuPiPei1"></odin:window>
		<table width="98%">
			<tr>
				<td><odin:groupBox title="查询条件">
					<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="aaz107" size="17" label="定点机构"
								data="['31010020007','上海市第一医院'],['31010020014','上海长海医院'],
								['31010020002','上海长征医院']" value="31010020002"
								colspan="2">
							</odin:select>
							<odin:textEdit property="ake006" size="17" label="医院名称" 
								colspan="2">
							</odin:textEdit>
							<odin:textEdit property="ake002" label="中心名称" size="17"
								colspan="2">
							</odin:textEdit>



						</tr>
							<odin:select property="ake003" codeType="ake003" label="目录类别"
								colspan="2" size="17" />
						<odin:textEdit property="ake005" label="医院编码" size="17"
							colspan="2">
						</odin:textEdit>
						<odin:textEdit property="ake001" label="中心编码" size="17"
							colspan="2">
						</odin:textEdit>



						<tr>
							<td colspan="3">

							<table>
								<tr>
									<odin:dateEdit property="aae030_str" onkeydown="doTab(this)"
										onblur="doTime(this)" label="生效时间" size="17" />
									<td nowrap>—</td>
									<odin:dateEdit property="aae030_end" onkeydown="doTab(this)"
										onblur="doAae031(this)" label="" size="17" />
								</tr>
							</table>
							</td>
							<td colspan="4">

							<table>
								<tr>
									<odin:dateEdit property="aae031_str" onkeydown="doTab(this)"
										onblur="doTime(this)" label="失效时间" size="17" />
									<td nowrap>—</td>
									<odin:dateEdit property="aae031_end" onkeydown="doTab(this)"
										onblur="doAae031(this)" label="" size="17" />
								</tr>
							</table>
							</td>



						</tr>
						<tr>
							<td colspan="3">

							<table>
								<tr>
									<odin:dateEdit property="aae015_str" onkeydown="doTab(this)"
										onblur="doTime(this)" label="审核时间" size="17" />
									<td nowrap>—</td>
									<odin:dateEdit property="aae015_end" onkeydown="doTab(this)"
										onblur="doAae031(this)" label="" size="17" />
								</tr>
							</table>
							</td>
							





						</tr>
						<tr>
							<td colspan="4">
							<table>
								<tr>
									<odin:select property="yxbz" label="状态"
										data="['1','有效'],['2','无效']" value="1" size="17" colspan="2" />
									<odin:select property="eaz002" label="审核标志"
										data="['0','未审核'],['1','审核通过'],['2','审核未通过']" value="0"
										size="10" colspan="2" />
									<odin:select property="aka063" label="类型" codeType="AKA063"></odin:select>
								</tr>
							</table>
							</td>
							<td align="right" colspan="4"><odin:button
								text="查询(<U>Q</U>)" handler="query" />
							</td>
						</tr>
						<tr>

							<odin:hidden property="aae030" />
							<odin:hidden property="aae031" />
							<odin:hidden property="flag" />



						</tr>
   
					</table>
				</odin:groupBox></td>
			</tr>
			
		</table>

		<odin:hidden property="grid1Data" />
		<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aka065" codeType="aka065"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae014" codeType="aae011"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar1">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"
				isLast="true"></odin:buttonForToolBar>


		</odin:toolBar>
		<odin:gridWithPagingTool property="grid1" autoFill="false"
			forceNoScroll="false" rowDbClick="rowDB" topToolBar="myToolBar1"
			url="/common/pageQueryAction.do?method=query" pageSize="100"
			title="审核信息" width="785" height="400">
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount">
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="aaz107" />
				<odin:gridDataCol name="aae030" />
				<odin:gridDataCol name="aae031" />
				<odin:gridDataCol name="ake003" />
				<odin:gridDataCol name="ake002" />
				<odin:gridDataCol name="ake001" />
				<odin:gridDataCol name="ake005" />
				<odin:gridDataCol name="ake006" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka065" />
				<odin:gridDataCol name="aka074" />
				<odin:gridDataCol name="aka070" />
				<odin:gridDataCol name="aka052" />
				<odin:gridDataCol name="aka068" />
				<odin:gridDataCol name="eke001" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aaz279" />
				<odin:gridDataCol name="aaz308" />

				<odin:gridDataCol name="eaz002" />
				<odin:gridDataCol name="aae015" />
				<odin:gridDataCol name="aae014" />





				<odin:gridDataCol name="aae036" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />

				<odin:gridColumn header="选择" width="40" gridName="grid1"
					dataIndex="check" header="selectall" editor="checkbox"
					edited="true" />

				<odin:gridColumn header="类别" dataIndex="ake003" codeType="ake003"
					editor="select" width="40" />

				<odin:gridColumn header="收费等级" dataIndex="aka065" edited="false"
					codeType="aka065" editor="select" width="80" />

				<odin:gridColumn header="中心名称" dataIndex="ake002" width="230" />

				<odin:gridColumn header="医院名称" dataIndex="ake006" width="220" />
				<odin:gridColumn header="剂型" dataIndex="aka070" width="80" />
				<odin:gridColumn header="定点机构" dataIndex="aae044" width="200" />
				<odin:gridColumn header="定点机构编码" dataIndex="aaz107" width="100" />
				<odin:gridColumn header="申请人" dataIndex="aae011" width="80" />
				<odin:gridColumn header="申请时间" dataIndex="aae127" width="80" />

				<odin:gridColumn header="中心编码" dataIndex="ake001" width="100" />
				<odin:gridColumn header="医院编码" dataIndex="ake005" width="100" />
				<odin:gridColumn header="收费类别" dataIndex="aka063" edited="false"
					codeType="aka063" editor="select" width="80" />

				<odin:gridColumn header="剂型" dataIndex="aka070" width="80" />
				<odin:gridColumn header="规格" dataIndex="aka074" width="80" />

				<odin:gridColumn header="单位" dataIndex="aka052" width="80" />
				<odin:gridColumn header="价格" dataIndex="aka068" width="80" />
				<odin:gridColumn header="产地" dataIndex="eke001" width="80" />


				<odin:gridColumn header="" dataIndex="aaz279" hidden="true"
					width="80" />
				<odin:gridColumn header="" dataIndex="aaz308" hidden="true"
					width="80" />
				<odin:gridColumn header="生效时间" dataIndex="aae030" width="100" />
				<odin:gridColumn header="失效时间" dataIndex="aae031" width="100" />


				<odin:gridColumn header="审核人" dataIndex="aae014" edited="false"
					 width="110" />
				<odin:gridColumn header="审核时间" dataIndex="aae015" width="110" />

				<odin:gridColumn header="审核标记" dataIndex="eaz002" hidden="true"
					width="80" isLast="true" />



			</odin:gridColumnModel>
			<odin:gridJsonData>
		{
       	data:[]
   	}				
</odin:gridJsonData>
		</odin:gridWithPagingTool>

		<table border="0" id="myform" align="center" width="98%"
			cellpadding="0" cellspacing="0">
			<tr>
				<td width="40"><odin:button property="shtg" text="批量审核通过"
					handler="allpass" /></td>
				<td width="400"></td>
 				<td width="40"></td>
				<td width="40"></td>
				<td width="40"></td>
				<td width="40"><odin:button property="shbtg" text="批量审核不通过"
					handler="noalladuit" /></td>

			</tr>
		</table>



	</odin:form>

	<script>
Ext.onReady(function(){
// document.all.aaz107.value="31010020014"  
	   query();
	      
	//    document.all.eke037.value="1";
	    
	 
	});
function oncle(obj){
 
if(obj.value==""){
document.all.aaz107.value=""; 
odin.setSelectValue("aae044","");



  }
}
</script>
</odin:base>



</body>


</html>
<tags:SysParam />

