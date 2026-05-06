<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老关系转出</title>
<odin:head/>
<script type="text/javascript" src="oldtransoutinfoexport.js"></script>
<script type="text/javascript" src="getPersonTransInfoStub.js"></script>
<script type="text/javascript" src="createTransferDataStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/basejs/insiis_sys.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<tags:SysParam/>
<odin:window src="/sys/text/simpleExpTextWindowNew.jsp" title="导出数据" id="simpleTextExpWin" height="160"></odin:window>

<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldagetransoutprint/SaveAction.do?method=save" method="post">	
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="queryPerson"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询"  handler="getInfo"/>
	<odin:separator />
	<odin:buttonForToolBar text="生成"  handler="createData"/>
	<odin:separator />
	<odin:buttonForToolBar isLast="true" text="导出"  handler="exportFile"/>
</odin:toolBar>


<table width="98%" align="center">
<tr><td>
	<odin:groupBox title="参数">
		<table  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		<tr>
			<odin:select property="ptt001" label="功能标识编码" editor="false" codeType="PTT001" value="T01021" filter=" aaa102 in ('T01021','T01011','T01031') "  required="true"></odin:select>
			<odin:textEdit property="fileName" label="文件名" width="210" readonly="true" required="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:textarea property="ptt105" cols="112" colspan="4" label="报文" rows="5" readonly="true"></odin:textarea>
		</tr>
		</table>
		</odin:groupBox>
</td>
</tr>
</table>
<odin:hidden property="aaz308"/>
<odin:hidden property="aac001"/>
<odin:hidden property="filename"/>
<odin:hidden property="flag"/>

<odin:editgrid property="grid1" title="联系函信息列表<选中一行点击生成>" sm="row" width="777" height="120" autoFill="false">
	<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check"></odin:gridDataCol>
		<odin:gridDataCol name="aaz308"></odin:gridDataCol>
		<odin:gridDataCol name="eab026"></odin:gridDataCol>
		<odin:gridDataCol name="aae135"></odin:gridDataCol>
		<odin:gridDataCol name="aac003"></odin:gridDataCol>
		<odin:gridDataCol name="eac001"></odin:gridDataCol>
		<odin:gridDataCol name="aae044"></odin:gridDataCol>
		<odin:gridDataCol name="aae036" isLast="true"></odin:gridDataCol>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn header="selectall" dataIndex="check" editor="checkbox" gridName="grid" width="25"/>
		<odin:gridColumn header="联系函记录ID" dataIndex="aaz308" editor="number" edited="false" hidden="true"/>
		<odin:gridColumn header="联系函编号" dataIndex="eab026"  width="110" editor="number" edited="false" />
		<odin:gridColumn header="身份证" dataIndex="aae135" width="110"  edited="false" />
		<odin:gridColumn header="姓名" dataIndex="aac003"  width="110" edited="false" />
		<odin:gridColumn header="原社保编码" dataIndex="eac001"  width="110" edited="false" />
		<odin:gridColumn header="转移所在单位" dataIndex="aae044"  width="170" edited="false" />
		<odin:gridColumn header="经办时间" dataIndex="aae036"  width="110" isLast="true" edited="false" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>		

<odin:gridSelectColJs name="aae160" codeType="AAE160"></odin:gridSelectColJs>
<odin:editgrid property="grid" title="转出表信息列表<选中一行点击生成>" sm="row" width="777" height="120" autoFill="false">
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
				<odin:gridDataCol name="check"></odin:gridDataCol>
				<odin:gridDataCol name="aaz308"></odin:gridDataCol>
				<odin:gridDataCol name="aac076"></odin:gridDataCol>
				<odin:gridDataCol name="aac077"></odin:gridDataCol>
				<odin:gridDataCol name="aac078"></odin:gridDataCol>
				<odin:gridDataCol name="aac079"></odin:gridDataCol>
				<odin:gridDataCol name="aac080"></odin:gridDataCol>
				<odin:gridDataCol name="eac073"></odin:gridDataCol>
				<odin:gridDataCol name="aae033"></odin:gridDataCol>
				<odin:gridDataCol name="aae035"></odin:gridDataCol>
				<odin:gridDataCol name="aae036"></odin:gridDataCol>
				<odin:gridDataCol name="aae160"></odin:gridDataCol>
				<odin:gridDataCol name="aae200"></odin:gridDataCol>
				<odin:gridDataCol name="aae201"></odin:gridDataCol>
				<odin:gridDataCol name="aic099"></odin:gridDataCol>
				<odin:gridDataCol name="aic100"></odin:gridDataCol>
				<odin:gridDataCol name="aic102"></odin:gridDataCol>
				<odin:gridDataCol name="aae011" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="selectall" dataIndex="check" editor="checkbox" gridName="grid" width="25"/>
				<odin:gridColumn header="养老保险转出记录ID" dataIndex="aaz308" editor="number" edited="false" hidden="true"/>
				<odin:gridColumn header="对方所在单位名称" dataIndex="aac076" editor="text" hidden="true" edited="false" width="110"/> 
				<odin:gridColumn header="对方社会保险机构名称" dataIndex="aac077" editor="text" edited="false" width="170"/>
				<odin:gridColumn header="对方社会保险机构帐号" dataIndex="aac078" hidden="true" editor="text" edited="false" width="130"/>
				<odin:gridColumn header="对方社会保险机构邮政编码" dataIndex="aac079" hidden="true" editor="text" edited="false" width="150"/>
				<odin:gridColumn header="对方社会保险机构开户行行号（代码）" dataIndex="aac080" hidden="true" editor="text" edited="false" width="170"/>
				<odin:gridColumn header="对方社会保险机构开户名称" dataIndex="eac073" hidden="true" editor="text" edited="false" width="150"/>
				<odin:gridColumn header="缴费截止时间" dataIndex="aae033" hidden="true" editor="number" edited="false" width="80" />
				<odin:gridColumn header="变更日期" dataIndex="aae035" hidden="true" editor="number" edited="false" width="60" />
				<odin:gridColumn header="经办时间" dataIndex="aae036" editor="text" edited="false" width="80" />
				<odin:gridColumn header="变更原因" dataIndex="aae160" editor="select" codeType="AAE160" edited="false" width="100" />
				<odin:gridColumn header="视同缴费月数" dataIndex="aae200" editor="number" edited="false" width="80" />
				<odin:gridColumn header="实际缴费月数" dataIndex="aae201" editor="number" edited="false" width="80" />
				<odin:gridColumn header="转移个人划转金额小计" dataIndex="aic099" hidden="true" editor="number" edited="false" width="130" />
				<odin:gridColumn header="转移单位划转金额小计" dataIndex="aic100" hidden="true" editor="number" edited="false" width="130" />
				<odin:gridColumn header="基金转移总额" dataIndex="aic102" editor="number" edited="false" width="160" />
				<odin:gridColumn header="经办人" dataIndex="aae011" edited="false" width="45" isLast="true"/>
				
			</odin:gridColumnModel>
			<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="grid2" title="转入信息列表<选中一行点击生成>" sm="row" width="777" height="120" autoFill="false">
	<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check"></odin:gridDataCol>
		<odin:gridDataCol name="aaz308"></odin:gridDataCol>
		<odin:gridDataCol name="aae135"></odin:gridDataCol>
		<odin:gridDataCol name="aac003"></odin:gridDataCol>
		<odin:gridDataCol name="eac001"></odin:gridDataCol>
		<odin:gridDataCol name="aae036" ></odin:gridDataCol>
		<odin:gridDataCol name="aae011" isLast="true"></odin:gridDataCol>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn header="selectall" dataIndex="check" editor="checkbox" gridName="grid" width="25"/>
		<odin:gridColumn header="联系函记录ID" dataIndex="aaz308" editor="number" edited="false" hidden="true"/>
		<odin:gridColumn header="身份证" dataIndex="aae135" width="110"  edited="false" />
		<odin:gridColumn header="姓名" dataIndex="aac003"  width="110" edited="false" />
		<odin:gridColumn header="社保编码" dataIndex="eac001"  width="110" edited="false" />
		<odin:gridColumn header="经办时间" dataIndex="aae036"  width="110" edited="false" />
		<odin:gridColumn header="经办人" dataIndex="aae011" edited="false" width="45" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="dataGrid" title="信息列表" sm="row" width="777" clicksToEdit="true" height="100" autoFill="false">
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
				<odin:gridDataCol name="ptt105" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="报文数据" dataIndex="ptt105" edited="true" width="500"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>



</odin:form>

</odin:base>
</body>

<script>
	Ext.onReady(function(){
		var date = new Date();
		date.format('Ymd');
	});
</script>



</html>

