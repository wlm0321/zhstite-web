<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=GBK">
	<title>财务数据到账</title>
	<odin:head/>
	<script type="text/javascript" src="financeArrival.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
	<tags:BasicExcelReadAndExp/>
	<odin:MDParam></odin:MDParam>
</head>
<body>
	<odin:base>
	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
	<odin:keyMap property="testAddKey">
	    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	
	<odin:form action="/com/insigma/siis/local/module/agentgrant/maintain/SaveAction.do?method=save" method="post">
	<tags:CivilInfo  onPersonSelected="setperson" onPersonCleared=""/>
	<odin:hidden property="saveDate"/>
	<odin:hidden property="rizhi"/> 
	<odin:hidden property="aac001"/>
	<odin:hidden property="aaz001"/>
	</odin:form>
	<tags:SysParam/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询"  handler="getInfo" iconCls="iconToolBarBtnQuery" />
		<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/agentgrant/financeArrival/SaveAction.do?method=save">
	<table width="100%" align="center" >   
		<tr>	
			<td>
				<odin:groupBox title="查询条件">
					<table width="100%"  cellpadding="0" cellspacing="0" >
					<odin:tabLayOut/>
						<tr>
							<tags:BasicCorpInfoSimple selectSuccess="setcompany"/>
							<odin:textEdit property="aae002" label="业务期"></odin:textEdit>
						</tr>
							<odin:select property="aae117" label="是否到账" value='0' data="['0','未到账'],['1','已到账']" ></odin:select>
						<tr>
						</tr>
					</table>
				</odin:groupBox>
			</td>
		</tr>
	<tr>
		<td>
			<odin:gridSelectColJs name="aae145" codeType="aae145" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
			<odin:gridSelectColJs name="eae014" codeType="eae014" ></odin:gridSelectColJs>	
			<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs>	
			<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs>		
			<odin:toolBar property="myToolBar">
	 			<odin:fill></odin:fill>
	 			<odin:separator />
	 			<odin:buttonForToolBar text="全选" handler="seleAll"  iconCls="iconToolBarBtnQuery" isLast="true"></odin:buttonForToolBar>
			</odin:toolBar>
			<odin:gridWithPagingTool  topToolBar="myToolBar"  property="list" title="调整人员查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
				width="780" height="490" url="/common/pageQueryAction.do?method=query" >
				<odin:gridJsonDataModel root="data" totalProperty="totalCount">
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aac003" />
					<odin:gridDataCol name="eac001" />
					<odin:gridDataCol name="aae135" />
					<odin:gridDataCol name="aab004" />
			   		<odin:gridDataCol name="aab001" />
			   		<odin:gridDataCol name="eaz070" />
			   		<odin:gridDataCol name="eaz035" />
			   		<odin:gridDataCol name="aaz308" />
			   		<odin:gridDataCol name="aac001" />
			   		<odin:gridDataCol name="aaz159" />
			   		<odin:gridDataCol name="aaz001" />
					<odin:gridDataCol name="aae002" />
					<odin:gridDataCol name="eae003" />
					<odin:gridDataCol name="eae014" />
					<odin:gridDataCol name="eac046" />
					<odin:gridDataCol name="eic013" />
					<odin:gridDataCol name="aae145" />
					<odin:gridDataCol name="aae008" />
					<odin:gridDataCol name="aae010" />
					<odin:gridDataCol name="eaz049" />
					<odin:gridDataCol name="aae009" />
					<odin:gridDataCol name="eac009" />
					<odin:gridDataCol name="eac014" />
					<odin:gridDataCol name="eac015" />
					<odin:gridDataCol name="eac016" />
					<odin:gridDataCol name="aae013" isLast="true"/>
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn />
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true"/>
					<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
					<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80" />
					<odin:gridColumn  header="身份证" dataIndex="aae135" width="140" />
					<odin:gridColumn  header="单位名称" dataIndex="aab004" width="140" />
					<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" />
					<odin:gridColumn  header="待遇支付档案ID" dataIndex="eaz047" width="80" hidden="true"/>
					<odin:gridColumn  header="月度待遇支付档案ID" dataIndex="eaz070" width="140" hidden="true"/>
					<odin:gridColumn  header="结算凭证号" dataIndex="eaz035" width="80" />
					<odin:gridColumn  header="事件id" dataIndex="aaz308" width="140" hidden="true"/>
					<odin:gridColumn  header="人员id" dataIndex="aac001" width="140" hidden="true"/>
					<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" width="140" hidden="true"/>
					<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="140" hidden="true"/>
					<odin:gridColumn  header="业务期" dataIndex="aae002" width="80" />
					<odin:gridColumn  header="待遇类别" dataIndex="eae003" width="80" editor="select"/>
					<odin:gridColumn  header="待遇支付类型" dataIndex="eae014" width="140" editor="select"/>
					<odin:gridColumn  header="支付金额" dataIndex="eac046" width="90"/>
					<odin:gridColumn  header="个人帐户支付额" dataIndex="eic013" width="140" />
					<odin:gridColumn  header="支付方式" dataIndex="aae145" width="140" editor="select"/>
					<odin:gridColumn  header="银行行号" dataIndex="aae008" width="140" editor="select" />
					<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="140"/>
					<odin:gridColumn  header="开户银行名称" dataIndex="eaz049" width="140" />
					<odin:gridColumn  header="银行账户名称" dataIndex="aae009" width="140" />
					<odin:gridColumn  header="收款人姓名" dataIndex="eac014" width="140"/>
					<odin:gridColumn  header="收款人地址" dataIndex="eac015" width="140"/>
					<odin:gridColumn  header="收款人邮政编码" dataIndex="eac016" width="140"/>
					<odin:gridColumn  header="备注" dataIndex="aae013" width="140"isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
						'totalCount':0,
				 		'data':[]	
					}
				</odin:gridJsonData>
			</odin:gridWithPagingTool>
		</td>
	</tr>
	
	</table>
	
	</odin:form>
	
	<tags:SysParam/>
	</odin:base>
</body>
</html>

